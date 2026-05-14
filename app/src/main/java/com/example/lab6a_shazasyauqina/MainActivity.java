package com.example.lab6a_shazasyauqina;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void noti(View view) {

        notificationDialog();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void notificationDialog() {

        NotificationManager notificationManager =
                (NotificationManager)
                        getSystemService(Context.NOTIFICATION_SERVICE);

        String NOTIFICATION_CHANNEL_ID = "ICT602";

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            @SuppressLint("WrongConstant")

            NotificationChannel notificationChannel =
                    new NotificationChannel(
                            NOTIFICATION_CHANNEL_ID,
                            "My Notifications",
                            NotificationManager.IMPORTANCE_MAX
                    );

            notificationChannel.setDescription(
                    "Sample Channel description");

            notificationChannel.enableLights(true);

            notificationChannel.setLightColor(Color.RED);

            notificationChannel.setVibrationPattern(
                    new long[]{0, 1000, 500, 1000});

            notificationChannel.enableVibration(true);

            notificationManager.createNotificationChannel(
                    notificationChannel);
        }

        Intent intent =
                new Intent(this, AfterNotification.class);

        PendingIntent pendingIntent =
                PendingIntent.getActivity(
                        this,
                        0,
                        intent,
                        PendingIntent.FLAG_IMMUTABLE
                );

        NotificationCompat.Builder notificationBuilder =
                new NotificationCompat.Builder(
                        this,
                        NOTIFICATION_CHANNEL_ID
                );

        notificationBuilder.setAutoCancel(true)
                .setDefaults(Notification.DEFAULT_ALL)
                .setWhen(System.currentTimeMillis())
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setContentTitle("sample notification")
                .setContentText("This is sample notification")
                .setContentInfo("Information")
                .setContentIntent(pendingIntent);

        notificationManager.notify(
                1,
                notificationBuilder.build()
        );

        mediaPlayer = MediaPlayer.create(this, R.raw.sound);

        mediaPlayer.start();

        mediaPlayer.setLooping(false);
    }
}
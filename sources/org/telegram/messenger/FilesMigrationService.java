package org.telegram.messenger;

import android.app.Activity;
import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import j$.util.stream.Stream;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class FilesMigrationService extends Service {
    public static boolean c = false;
    public static boolean d = false;
    public static xc0 e = null;
    public static boolean f = false;
    public int a;
    public int b;

    public static void a(dk3 dk3Var) {
        boolean z = false;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("systemConfig", 0);
        if (!Environment.isExternalStorageLegacy() || sharedPreferences.getBoolean("migration_to_scoped_storage_finished", false) || sharedPreferences.getInt("migration_to_scoped_storage_count", 0) >= 5 || f || e != null || d) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (!TextUtils.isEmpty(yda.c0)) {
                ArrayList g1 = pm.g1();
                int size = g1.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    File file = (File) g1.get(i);
                    if (file.getAbsolutePath().startsWith(yda.c0)) {
                        externalStorageDirectory = file;
                        break;
                    }
                    i++;
                }
            }
            c = new File(externalStorageDirectory, "Telegram").exists();
        }
        if (!c) {
            sharedPreferences.edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
            return;
        }
        xc0 xc0Var = new xc0(dk3Var.getParentActivity(), z);
        xc0Var.l1 = dk3Var;
        xc0Var.setCanceledOnTouchOutside(false);
        Activity parentActivity = dk3Var.getParentActivity();
        LinearLayout n = vd4.n(parentActivity, 1);
        s0b s0bVar = new s0b(parentActivity, xc0Var.a);
        s0bVar.setStickerNum(7);
        s0bVar.getImageReceiver().L(1);
        n.addView(s0bVar, f2i.t(jq7.Z1, jq7.Z1, 1, 0, 16, 0, 0));
        TextView textView = new TextView(parentActivity);
        textView.setGravity(8388611);
        int i2 = eve.d5;
        vd4.x(textView, i2, null, 1, 20.0f);
        textView.setText(md6.M0(2131748032, null));
        n.addView(textView, f2i.d(-1, -2.0f, 0, 21.0f, 30.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(8388611);
        textView2.setTextSize(1, 15.0f);
        fwe.X(textView2, i2, null);
        textView2.setText(pm.X2(md6.M0(2131748033, null)));
        n.addView(textView2, f2i.d(-1, -2.0f, 0, 21.0f, 15.0f, 21.0f, 16.0f));
        TextView textView3 = new TextView(parentActivity);
        textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        textView3.setGravity(17);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setText(md6.M0(2131748034, null));
        fwe.X(textView3, eve.Bi, null);
        textView3.setBackground(wue.f(eve.xi, 6.0f));
        n.addView(textView3, f2i.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
        textView3.setOnClickListener(new af3(xc0Var, (byte) 12));
        ScrollView scrollView = new ScrollView(parentActivity);
        scrollView.addView(n);
        xc0Var.Q = scrollView;
        e = xc0Var;
        xc0Var.show();
        f = true;
        sharedPreferences.edit().putInt("migration_to_scoped_storage_count", sharedPreferences.getInt("migration_to_scoped_storage_count", 0) + 1).apply();
    }

    public static int b(File file) {
        File[] listFiles;
        if (!file.exists() || (listFiles = file.listFiles()) == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < listFiles.length; i2++) {
            i = listFiles[i2].isDirectory() ? b(listFiles[i2]) + i : i + 1;
        }
        return i;
    }

    public final void c(File file, File file2) {
        Stream convert;
        if (file.exists()) {
            if (file2.exists() || file2.mkdir()) {
                try {
                    convert = Stream.VivifiedWrapper.convert(Files.list(file.toPath()));
                    try {
                        convert.forEach(new cy2(this, file2, (byte) 1));
                        convert.close();
                    } finally {
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                try {
                    file.delete();
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        is7.c();
        vd4.u();
        Notification build = ol.b(this, is7.n0).setContentTitle(md6.M0(2131748031, null)).setAutoCancel(false).setSmallIcon(R.drawable.notification).build();
        d = true;
        new oe4(this).start();
        try {
            startForeground(jq7.X4, build);
        } catch (Throwable th) {
            xc4.g(th, true);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void onTimeout(int i, int i2) {
        xc4.b("FilesMigrationService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

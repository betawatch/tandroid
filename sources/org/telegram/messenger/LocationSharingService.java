package org.telegram.messenger;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class LocationSharingService extends Service implements fq7 {
    public static final /* synthetic */ int d = 0;
    public wq7 a;
    public Handler b;
    public mf6 c;

    public LocationSharingService() {
        jq7.e().a(this, jq7.M4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = df6.f(i).M;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = df6.f(i).M;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((cf6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(r4.e).getCurrentTime()) * 1000);
                }
                i2++;
                z = true;
            }
        }
        if (z) {
            if (z2 || j > 0) {
                try {
                    Context context = a.b;
                    Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                    intent.setAction("org.tmessages.openlocations");
                    intent.addCategory("android.intent.category.LAUNCHER");
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 167772160);
                    Intent intent2 = new Intent(context, (Class<?>) StopLiveLocationReceiver.class);
                    String M0 = md6.M0(2131748475, null);
                    is7.c();
                    wq7 wq7Var = new wq7(context, is7.n0);
                    wq7Var.F.icon = R.drawable.live_loc;
                    wq7Var.e(md6.M0(2131748474, null));
                    wq7Var.d(M0);
                    rq7 rq7Var = new rq7((byte) 0);
                    rq7Var.f = wq7.c(M0);
                    wq7Var.i(rq7Var);
                    wq7Var.g = activity;
                    wq7Var.f(16, true);
                    wq7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), md6.M0(2131744221, null));
                    if (!z2) {
                        wq7Var.B = j;
                    }
                    new or7(context).e("live_location_paused", 6, wq7Var.b());
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
        }
    }

    public final void c(boolean z) {
        String G;
        String M0;
        if (this.a != null) {
            ArrayList a = a();
            if (a.size() == 1) {
                cf6 cf6Var = (cf6) a.get(0);
                long E0 = n57.E0(cf6Var.h.k);
                int i = cf6Var.h.K1;
                if (pth.D(E0)) {
                    G = hif.k(rd7.w1(i).b2(Long.valueOf(E0)), true);
                    M0 = md6.M0(2131753918, null);
                } else {
                    jlb O0 = rd7.w1(i).O0(Long.valueOf(-E0));
                    G = O0 != null ? O0.title : "";
                    M0 = md6.M0(2131753917, null);
                }
            } else {
                G = md6.G(a.size(), "Chats", new Object[0]);
                M0 = md6.M0(2131753916, null);
            }
            String format = String.format(M0, md6.M0(2131753919, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new or7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i != jq7.M4 || (handler = this.b) == null) {
            return;
        }
        handler.post(new mf6(this, (byte) 1));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Handler handler = new Handler();
        this.b = handler;
        mf6 mf6Var = new mf6(this, (byte) 0);
        this.c = mf6Var;
        handler.postDelayed(mf6Var, 1000L);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new or7(a.b).b(6, null);
        jq7.e().n(this, jq7.M4);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (a().isEmpty()) {
            stopSelf();
            return 2;
        }
        try {
            if (this.a == null) {
                Intent intent2 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                intent2.setAction("org.tmessages.openlocations");
                intent2.addCategory("android.intent.category.LAUNCHER");
                PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                wq7 wq7Var = new wq7(a.b, null);
                this.a = wq7Var;
                wq7Var.F.when = System.currentTimeMillis();
                wq7 wq7Var2 = this.a;
                wq7Var2.F.icon = R.drawable.live_loc;
                wq7Var2.g = activity;
                is7.c();
                wq7 wq7Var3 = this.a;
                wq7Var3.y = is7.n0;
                wq7Var3.e(md6.M0(R.string.AppName, null));
                Intent intent3 = new Intent(a.b, (Class<?>) StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), md6.M0(2131744221, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                try {
                    startForeground(6, b, 8);
                } catch (Throwable th) {
                    xc4.g(th, true);
                    b();
                    stopSelf();
                    return 2;
                }
            }
            new or7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th2) {
            xc4.g(th2, true);
            return 2;
        }
    }
}

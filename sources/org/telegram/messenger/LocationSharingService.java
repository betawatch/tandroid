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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class LocationSharingService extends Service implements nu7 {
    public static final /* synthetic */ int d = 0;
    public ev7 a;
    public Handler b;
    public mj6 c;

    public LocationSharingService() {
        ru7.e().a(this, ru7.I4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = dj6.f(i).J;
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
            ArrayList arrayList = dj6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((cj6) arrayList.get(i2)).c;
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
                    String M0 = jh6.M0(2131748566, null);
                    pw7.c();
                    ev7 ev7Var = new ev7(context, pw7.k0);
                    ev7Var.F.icon = R.drawable.live_loc;
                    ev7Var.e(jh6.M0(2131748565, null));
                    ev7Var.d(M0);
                    zu7 zu7Var = new zu7((byte) 0);
                    zu7Var.f = ev7.c(M0);
                    ev7Var.i(zu7Var);
                    ev7Var.g = activity;
                    ev7Var.f(16, true);
                    ev7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), jh6.M0(2131744414, null));
                    if (!z2) {
                        ev7Var.B = j;
                    }
                    new wv7(context).e("live_location_paused", 6, ev7Var.b());
                } catch (Throwable th) {
                    lf4.g(th, true);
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
                cj6 cj6Var = (cj6) a.get(0);
                long B0 = ca7.B0(cj6Var.h.k);
                int i = cj6Var.h.K1;
                if (fi3.D(B0)) {
                    G = rjc.k(li7.s1(i).X1(Long.valueOf(B0)), true);
                    M0 = jh6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(-B0));
                    G = M02 != null ? M02.title : "";
                    M0 = jh6.M0(2131753949, null);
                }
            } else {
                G = jh6.G(a.size(), "Chats", new Object[0]);
                M0 = jh6.M0(2131753948, null);
            }
            String format = String.format(M0, jh6.M0(2131753951, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new wv7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i != ru7.I4 || (handler = this.b) == null) {
            return;
        }
        handler.post(new mj6(this, (byte) 1));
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
        mj6 mj6Var = new mj6(this, (byte) 0);
        this.c = mj6Var;
        handler.postDelayed(mj6Var, 1000L);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new wv7(a.b).b(6, null);
        ru7.e().n(this, ru7.I4);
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
                ev7 ev7Var = new ev7(a.b, null);
                this.a = ev7Var;
                ev7Var.F.when = System.currentTimeMillis();
                ev7 ev7Var2 = this.a;
                ev7Var2.F.icon = R.drawable.live_loc;
                ev7Var2.g = activity;
                pw7.c();
                ev7 ev7Var3 = this.a;
                ev7Var3.y = pw7.k0;
                ev7Var3.e(jh6.M0(R.string.AppName, null));
                Intent intent3 = new Intent(a.b, (Class<?>) StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), jh6.M0(2131744414, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                try {
                    startForeground(6, b, 8);
                } catch (Throwable th) {
                    lf4.g(th, true);
                    b();
                    stopSelf();
                    return 2;
                }
            }
            new wv7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th2) {
            lf4.g(th2, true);
            return 2;
        }
    }
}

package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements hq7 {
    public yq7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        lq7.e().a(this, lq7.E5);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != lq7.D5) {
            if (i == lq7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
                stopSelf();
                return;
            }
            return;
        }
        String str2 = this.b;
        if (str2 == null || !str2.equals((String) objArr[0])) {
            return;
        }
        float floatValue = ((Float) objArr[1]).floatValue();
        this.c = floatValue;
        yq7 yq7Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        yq7Var.n = (byte) 100;
        yq7Var.o = round;
        yq7Var.p = z;
        try {
            new qr7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Exception unused) {
        }
        new qr7(a.b).b(33, null);
        lq7.e().n(this, lq7.E5);
        lq7.f(this.d).n(this, lq7.D5);
        if (g11.a) {
            ed4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = lq7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", wec.t0);
        this.d = intExtra;
        if (!wec.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                lq7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                lq7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (g11.a) {
            ed4.b("start upload story");
        }
        if (this.a == null) {
            ls7.c();
            yq7 yq7Var = new yq7(a.b, null);
            this.a = yq7Var;
            yq7Var.F.icon = R.drawable.stat_sys_upload;
            yq7Var.F.when = System.currentTimeMillis();
            yq7 yq7Var2 = this.a;
            yq7Var2.y = ls7.k0;
            yq7Var2.e(xd6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(xd6.M0(2131744097, null));
            this.a.d(xd6.M0(2131744097, null));
        }
        this.c = 0.0f;
        yq7 yq7Var3 = this.a;
        yq7Var3.n = (byte) 100;
        yq7Var3.o = 0;
        yq7Var3.p = false;
        try {
            startForeground(33, yq7Var3.b());
        } catch (Throwable th) {
            ed4.g(th, true);
        }
        try {
            new qr7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            ed4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ed4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

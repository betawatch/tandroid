package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements f38 {
    public w38 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        j38.e().a(this, j38.K5);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != j38.J5) {
            if (i == j38.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        w38 w38Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        w38Var.n = (byte) 100;
        w38Var.o = round;
        w38Var.p = z;
        try {
            new o48(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            tk4.g(th, true);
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
        new o48(a.b).b(33, null);
        j38.e().n(this, j38.K5);
        j38.f(this.d).n(this, j38.J5);
        if (g41.a) {
            tk4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = j38.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", hwc.w0);
        this.d = intExtra;
        if (!hwc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                j38.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                j38.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (g41.a) {
            tk4.b("start upload story");
        }
        if (this.a == null) {
            h58.c();
            w38 w38Var = new w38(a.b, null);
            this.a = w38Var;
            w38Var.F.icon = R.drawable.stat_sys_upload;
            w38Var.F.when = System.currentTimeMillis();
            w38 w38Var2 = this.a;
            w38Var2.y = h58.n0;
            w38Var2.e(xo6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(xo6.M0(2131743898, null));
            this.a.d(xo6.M0(2131743898, null));
        }
        this.c = 0.0f;
        w38 w38Var3 = this.a;
        w38Var3.n = (byte) 100;
        w38Var3.o = 0;
        w38Var3.p = false;
        try {
            startForeground(33, w38Var3.b());
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        try {
            new o48(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            tk4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        tk4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ImportingService extends Service implements f38 {
    public w38 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            j38.f(i).a(this, j38.x1);
            j38.f(i).a(this, j38.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (eqa.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i != j38.x1 && i != j38.y1) || a() || a()) {
            return;
        }
        stopSelf();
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
        } catch (Throwable unused) {
        }
        new o48(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            j38.f(i).n(this, j38.x1);
            j38.f(i).n(this, j38.y1);
        }
        if (g41.a) {
            tk4.b("destroy import service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (eqa.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (g41.a) {
            tk4.b("start import service");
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
            int i4 = 0;
            while (true) {
                if (i4 >= 4) {
                    z = false;
                    break;
                }
                if (eqa.B(i4).H.m() != 0) {
                    z = true;
                    break;
                }
                i4++;
            }
            w38 w38Var3 = this.a;
            if (z) {
                w38Var3.k(xo6.M0(2131748906, null));
                this.a.d(xo6.M0(2131748906, null));
            } else {
                w38Var3.k(xo6.M0(2131748905, null));
                this.a.d(xo6.M0(2131748905, null));
            }
        }
        w38 w38Var4 = this.a;
        w38Var4.n = (byte) 100;
        w38Var4.o = 0;
        w38Var4.p = true;
        try {
            startForeground(5, w38Var4.b());
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        new o48(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        tk4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

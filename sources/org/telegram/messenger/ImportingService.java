package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ImportingService extends Service implements m28 {
    public d38 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            q28.f(i).a(this, q28.x1);
            q28.f(i).a(this, q28.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (xoa.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i != q28.x1 && i != q28.y1) || a() || a()) {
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
        new v38(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            q28.f(i).n(this, q28.x1);
            q28.f(i).n(this, q28.y1);
        }
        if (z31.a) {
            lk4.b("destroy import service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (xoa.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (z31.a) {
            lk4.b("start import service");
        }
        if (this.a == null) {
            o48.c();
            d38 d38Var = new d38(a.b, null);
            this.a = d38Var;
            d38Var.F.icon = R.drawable.stat_sys_upload;
            d38Var.F.when = System.currentTimeMillis();
            d38 d38Var2 = this.a;
            d38Var2.y = o48.n0;
            d38Var2.e(oo6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            int i4 = 0;
            while (true) {
                if (i4 >= 4) {
                    z = false;
                    break;
                }
                if (xoa.B(i4).H.m() != 0) {
                    z = true;
                    break;
                }
                i4++;
            }
            d38 d38Var3 = this.a;
            if (z) {
                d38Var3.k(oo6.M0(2131748909, null));
                this.a.d(oo6.M0(2131748909, null));
            } else {
                d38Var3.k(oo6.M0(2131748908, null));
                this.a.d(oo6.M0(2131748908, null));
            }
        }
        d38 d38Var4 = this.a;
        d38Var4.n = (byte) 100;
        d38Var4.o = 0;
        d38Var4.p = true;
        try {
            startForeground(5, d38Var4.b());
        } catch (Throwable th) {
            lk4.g(th, true);
        }
        new v38(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        lk4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

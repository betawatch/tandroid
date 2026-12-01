package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ImportingService extends Service implements jr7 {
    public as7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            nr7.f(i).a(this, nr7.v1);
            nr7.f(i).a(this, nr7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (nca.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i != nr7.v1 && i != nr7.w1) || a() || a()) {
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
        new ss7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            nr7.f(i).n(this, nr7.v1);
            nr7.f(i).n(this, nr7.w1);
        }
        if (r11.a) {
            ae4.b("destroy import service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (nca.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (r11.a) {
            ae4.b("start import service");
        }
        if (this.a == null) {
            ot7.c();
            as7 as7Var = new as7(a.b, null);
            this.a = as7Var;
            as7Var.F.icon = R.drawable.stat_sys_upload;
            as7Var.F.when = System.currentTimeMillis();
            as7 as7Var2 = this.a;
            as7Var2.y = ot7.k0;
            as7Var2.e(ve6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            int i4 = 0;
            while (true) {
                if (i4 >= 4) {
                    z = false;
                    break;
                }
                if (nca.B(i4).E.m() != 0) {
                    z = true;
                    break;
                }
                i4++;
            }
            as7 as7Var3 = this.a;
            if (z) {
                as7Var3.k(ve6.M0(2131749013, null));
                this.a.d(ve6.M0(2131749013, null));
            } else {
                as7Var3.k(ve6.M0(2131749012, null));
                this.a.d(ve6.M0(2131749012, null));
            }
        }
        as7 as7Var4 = this.a;
        as7Var4.n = (byte) 100;
        as7Var4.o = 0;
        as7Var4.p = true;
        try {
            startForeground(5, as7Var4.b());
        } catch (Throwable th) {
            ae4.g(th, true);
        }
        new ss7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ae4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

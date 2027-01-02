package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ImportingService extends Service implements fq7 {
    public wq7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            jq7.f(i).a(this, jq7.x1);
            jq7.f(i).a(this, jq7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (u6a.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i != jq7.x1 && i != jq7.y1) || a() || a()) {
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
        new or7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            jq7.f(i).n(this, jq7.x1);
            jq7.f(i).n(this, jq7.y1);
        }
        if (i21.a) {
            xc4.b("destroy import service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (u6a.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (i21.a) {
            xc4.b("start import service");
        }
        if (this.a == null) {
            is7.c();
            wq7 wq7Var = new wq7(a.b, null);
            this.a = wq7Var;
            wq7Var.F.icon = R.drawable.stat_sys_upload;
            wq7Var.F.when = System.currentTimeMillis();
            wq7 wq7Var2 = this.a;
            wq7Var2.y = is7.n0;
            wq7Var2.e(md6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            int i4 = 0;
            while (true) {
                if (i4 >= 4) {
                    z = false;
                    break;
                }
                if (u6a.B(i4).H.m() != 0) {
                    z = true;
                    break;
                }
                i4++;
            }
            wq7 wq7Var3 = this.a;
            if (z) {
                wq7Var3.k(md6.M0(2131748909, null));
                this.a.d(md6.M0(2131748909, null));
            } else {
                wq7Var3.k(md6.M0(2131748908, null));
                this.a.d(md6.M0(2131748908, null));
            }
        }
        wq7 wq7Var4 = this.a;
        wq7Var4.n = (byte) 100;
        wq7Var4.o = 0;
        wq7Var4.p = true;
        try {
            startForeground(5, wq7Var4.b());
        } catch (Throwable th) {
            xc4.g(th, true);
        }
        new or7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        xc4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

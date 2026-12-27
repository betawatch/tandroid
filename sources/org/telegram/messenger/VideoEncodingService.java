package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements m28 {
    public static VideoEncodingService e;
    public d38 a;
    public k17 b;
    public int c;
    public String d;

    public final void a(k17 k17Var) {
        k17 k17Var2 = this.b;
        if (k17Var2 == k17Var) {
            return;
        }
        int i = q28.W1;
        int i2 = q28.X1;
        int i3 = q28.Y1;
        if (k17Var2 != null) {
            q28.f(this.c).n(this, i3);
            q28.f(this.c).n(this, i2);
            q28.f(this.c).n(this, i);
        }
        if (k17Var != null) {
            hh7 hh7Var = k17Var.a;
            boolean z = hh7Var != null && hh7.F3(hh7Var.k);
            boolean z2 = k17Var.d;
            d38 d38Var = this.a;
            if (z2) {
                d38Var.k(oo6.M0(2131751691, null));
                this.a.d(oo6.M0(2131751691, null));
            } else if (z) {
                d38Var.k(oo6.M0(2131745135, null));
                this.a.d(oo6.M0(2131745135, null));
            } else {
                d38Var.k(oo6.M0(2131745132, null));
                this.a.d(oo6.M0(2131745132, null));
            }
            d38 d38Var2 = this.a;
            d38Var2.n = (byte) 100;
            d38Var2.o = 0;
            d38Var2.p = true;
        }
        this.b = k17Var;
        int i4 = k17Var.c;
        this.c = i4;
        this.d = k17Var.a.k.attachPath;
        q28.f(i4).a(this, i3);
        q28.f(this.c).a(this, i2);
        q28.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new v38(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != q28.Y1) {
            if (i == q28.W1 || i == q28.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    an.h3(new hie(this, c == true ? 1 : 0));
                    return;
                }
                return;
            }
            return;
        }
        String str4 = (String) objArr[0];
        if (i2 == this.c && (str2 = this.d) != null && str2.equals(str4)) {
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            int i3 = (int) (min * 100.0f);
            d38 d38Var = this.a;
            boolean z = i3 == 0;
            d38Var.n = (byte) 100;
            d38Var.o = i3;
            d38Var.p = z;
            b();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        e = null;
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        new v38(a.b).b(4, null);
        q28.f(this.c).n(this, q28.Y1);
        q28.f(this.c).n(this, q28.X1);
        q28.f(this.c).n(this, q28.W1);
        this.b = null;
        if (z31.a) {
            lk4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        k17 k17Var;
        if (e != null || (k17Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            o48.c();
            d38 d38Var = new d38(a.b, o48.n0);
            this.a = d38Var;
            d38Var.F.icon = R.drawable.stat_sys_upload;
            d38Var.F.when = System.currentTimeMillis();
            d38 d38Var2 = this.a;
            d38Var2.y = o48.n0;
            d38Var2.e(oo6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(k17Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            lk4.g(th, true);
        }
        an.h3(new hie(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        lk4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

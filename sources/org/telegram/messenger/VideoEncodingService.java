package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements ss7 {
    public static VideoEncodingService e;
    public jt7 a;
    public is6 b;
    public int c;
    public String d;

    public final void a(is6 is6Var) {
        is6 is6Var2 = this.b;
        if (is6Var2 == is6Var) {
            return;
        }
        int i = ws7.W1;
        int i2 = ws7.X1;
        int i3 = ws7.Y1;
        if (is6Var2 != null) {
            ws7.f(this.c).n(this, i3);
            ws7.f(this.c).n(this, i2);
            ws7.f(this.c).n(this, i);
        }
        if (is6Var != null) {
            z77 z77Var = is6Var.a;
            boolean z = z77Var != null && z77.H3(z77Var.k);
            boolean z2 = is6Var.d;
            jt7 jt7Var = this.a;
            if (z2) {
                jt7Var.k(rf6.M0(2131751691, null));
                this.a.d(rf6.M0(2131751691, null));
            } else if (z) {
                jt7Var.k(rf6.M0(2131745102, null));
                this.a.d(rf6.M0(2131745102, null));
            } else {
                jt7Var.k(rf6.M0(2131745099, null));
                this.a.d(rf6.M0(2131745099, null));
            }
            jt7 jt7Var2 = this.a;
            jt7Var2.n = (byte) 100;
            jt7Var2.o = 0;
            jt7Var2.p = true;
        }
        this.b = is6Var;
        int i4 = is6Var.c;
        this.c = i4;
        this.d = is6Var.a.k.attachPath;
        ws7.f(i4).a(this, i3);
        ws7.f(this.c).a(this, i2);
        ws7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new bu7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != ws7.Y1) {
            if (i == ws7.W1 || i == ws7.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    pm.h3(new fmf(this, c == true ? 1 : 0));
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
            jt7 jt7Var = this.a;
            boolean z = i3 == 0;
            jt7Var.n = (byte) 100;
            jt7Var.o = i3;
            jt7Var.p = z;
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
        new bu7(a.b).b(4, null);
        ws7.f(this.c).n(this, ws7.Y1);
        ws7.f(this.c).n(this, ws7.X1);
        ws7.f(this.c).n(this, ws7.W1);
        this.b = null;
        if (n21.a) {
            qe4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        is6 is6Var;
        if (e != null || (is6Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            vu7.c();
            jt7 jt7Var = new jt7(a.b, vu7.n0);
            this.a = jt7Var;
            jt7Var.F.icon = R.drawable.stat_sys_upload;
            jt7Var.F.when = System.currentTimeMillis();
            jt7 jt7Var2 = this.a;
            jt7Var2.y = vu7.n0;
            jt7Var2.e(rf6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(is6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        pm.h3(new fmf(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        qe4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

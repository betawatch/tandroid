package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements kr7 {
    public static VideoEncodingService e;
    public bs7 a;
    public wr6 b;
    public int c;
    public String d;

    public final void a(wr6 wr6Var) {
        wr6 wr6Var2 = this.b;
        if (wr6Var2 == wr6Var) {
            return;
        }
        int i = or7.U1;
        int i2 = or7.V1;
        int i3 = or7.W1;
        if (wr6Var2 != null) {
            or7.f(this.c).n(this, i3);
            or7.f(this.c).n(this, i2);
            or7.f(this.c).n(this, i);
        }
        if (wr6Var != null) {
            z77 z77Var = wr6Var.a;
            boolean z = z77Var != null && z77.t3(z77Var.k);
            boolean z2 = wr6Var.d;
            bs7 bs7Var = this.a;
            if (z2) {
                bs7Var.k(ue6.M0(2131751725, null));
                this.a.d(ue6.M0(2131751725, null));
            } else if (z) {
                bs7Var.k(ue6.M0(2131745297, null));
                this.a.d(ue6.M0(2131745297, null));
            } else {
                bs7Var.k(ue6.M0(2131745294, null));
                this.a.d(ue6.M0(2131745294, null));
            }
            bs7 bs7Var2 = this.a;
            bs7Var2.n = (byte) 100;
            bs7Var2.o = 0;
            bs7Var2.p = true;
        }
        this.b = wr6Var;
        int i4 = wr6Var.c;
        this.c = i4;
        this.d = wr6Var.a.k.attachPath;
        or7.f(i4).a(this, i3);
        or7.f(this.c).a(this, i2);
        or7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new ts7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != or7.W1) {
            if (i == or7.U1 || i == or7.V1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    gl.d3(new wjc(this, c == true ? 1 : 0));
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
            bs7 bs7Var = this.a;
            boolean z = i3 == 0;
            bs7Var.n = (byte) 100;
            bs7Var.o = i3;
            bs7Var.p = z;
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
        new ts7(a.b).b(4, null);
        or7.f(this.c).n(this, or7.W1);
        or7.f(this.c).n(this, or7.V1);
        or7.f(this.c).n(this, or7.U1);
        this.b = null;
        if (r11.a) {
            zd4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        wr6 wr6Var;
        if (e != null || (wr6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            pt7.c();
            bs7 bs7Var = new bs7(a.b, pt7.k0);
            this.a = bs7Var;
            bs7Var.F.icon = R.drawable.stat_sys_upload;
            bs7Var.F.when = System.currentTimeMillis();
            bs7 bs7Var2 = this.a;
            bs7Var2.y = pt7.k0;
            bs7Var2.e(ue6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(wr6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        gl.d3(new wjc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zd4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

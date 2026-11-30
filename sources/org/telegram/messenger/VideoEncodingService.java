package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements ap7 {
    public static VideoEncodingService e;
    public rp7 a;
    public wp6 b;
    public int c;
    public String d;

    public final void a(wp6 wp6Var) {
        wp6 wp6Var2 = this.b;
        if (wp6Var2 == wp6Var) {
            return;
        }
        int i = ep7.U1;
        int i2 = ep7.V1;
        int i3 = ep7.W1;
        if (wp6Var2 != null) {
            ep7.f(this.c).n(this, i3);
            ep7.f(this.c).n(this, i2);
            ep7.f(this.c).n(this, i);
        }
        if (wp6Var != null) {
            y57 y57Var = wp6Var.a;
            boolean z = y57Var != null && y57.t3(y57Var.k);
            boolean z2 = wp6Var.d;
            rp7 rp7Var = this.a;
            if (z2) {
                rp7Var.k(sc6.M0(2131751725, null));
                this.a.d(sc6.M0(2131751725, null));
            } else if (z) {
                rp7Var.k(sc6.M0(2131745299, null));
                this.a.d(sc6.M0(2131745299, null));
            } else {
                rp7Var.k(sc6.M0(2131745296, null));
                this.a.d(sc6.M0(2131745296, null));
            }
            rp7 rp7Var2 = this.a;
            rp7Var2.n = (byte) 100;
            rp7Var2.o = 0;
            rp7Var2.p = true;
        }
        this.b = wp6Var;
        int i4 = wp6Var.c;
        this.c = i4;
        this.d = wp6Var.a.k.attachPath;
        ep7.f(i4).a(this, i3);
        ep7.f(this.c).a(this, i2);
        ep7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new jq7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != ep7.W1) {
            if (i == ep7.U1 || i == ep7.V1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    gl.d3(new ghc(this, c == true ? 1 : 0));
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
            rp7 rp7Var = this.a;
            boolean z = i3 == 0;
            rp7Var.n = (byte) 100;
            rp7Var.o = i3;
            rp7Var.p = z;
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
        new jq7(a.b).b(4, null);
        ep7.f(this.c).n(this, ep7.W1);
        ep7.f(this.c).n(this, ep7.V1);
        ep7.f(this.c).n(this, ep7.U1);
        this.b = null;
        if (g11.a) {
            yc4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        wp6 wp6Var;
        if (e != null || (wp6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            dr7.c();
            rp7 rp7Var = new rp7(a.b, dr7.k0);
            this.a = rp7Var;
            rp7Var.F.icon = R.drawable.stat_sys_upload;
            rp7Var.F.when = System.currentTimeMillis();
            rp7 rp7Var2 = this.a;
            rp7Var2.y = dr7.k0;
            rp7Var2.e(sc6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(wp6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            yc4.g(th, true);
        }
        gl.d3(new ghc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        yc4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

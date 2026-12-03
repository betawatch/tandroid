package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements as7 {
    public static VideoEncodingService e;
    public rs7 a;
    public qs6 b;
    public int c;
    public String d;

    public final void a(qs6 qs6Var) {
        qs6 qs6Var2 = this.b;
        if (qs6Var2 == qs6Var) {
            return;
        }
        int i = es7.U1;
        int i2 = es7.V1;
        int i3 = es7.W1;
        if (qs6Var2 != null) {
            es7.f(this.c).n(this, i3);
            es7.f(this.c).n(this, i2);
            es7.f(this.c).n(this, i);
        }
        if (qs6Var != null) {
            t87 t87Var = qs6Var.a;
            boolean z = t87Var != null && t87.t3(t87Var.k);
            boolean z2 = qs6Var.d;
            rs7 rs7Var = this.a;
            if (z2) {
                rs7Var.k(pf6.M0(2131751725, null));
                this.a.d(pf6.M0(2131751725, null));
            } else if (z) {
                rs7Var.k(pf6.M0(2131745294, null));
                this.a.d(pf6.M0(2131745294, null));
            } else {
                rs7Var.k(pf6.M0(2131745291, null));
                this.a.d(pf6.M0(2131745291, null));
            }
            rs7 rs7Var2 = this.a;
            rs7Var2.n = (byte) 100;
            rs7Var2.o = 0;
            rs7Var2.p = true;
        }
        this.b = qs6Var;
        int i4 = qs6Var.c;
        this.c = i4;
        this.d = qs6Var.a.k.attachPath;
        es7.f(i4).a(this, i3);
        es7.f(this.c).a(this, i2);
        es7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new jt7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != es7.W1) {
            if (i == es7.U1 || i == es7.V1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    ol.d3(new qkc(this, c == true ? 1 : 0));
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
            rs7 rs7Var = this.a;
            boolean z = i3 == 0;
            rs7Var.n = (byte) 100;
            rs7Var.o = i3;
            rs7Var.p = z;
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
        new jt7(a.b).b(4, null);
        es7.f(this.c).n(this, es7.W1);
        es7.f(this.c).n(this, es7.V1);
        es7.f(this.c).n(this, es7.U1);
        this.b = null;
        if (d21.a) {
            ve4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        qs6 qs6Var;
        if (e != null || (qs6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            fu7.c();
            rs7 rs7Var = new rs7(a.b, fu7.k0);
            this.a = rs7Var;
            rs7Var.F.icon = R.drawable.stat_sys_upload;
            rs7Var.F.when = System.currentTimeMillis();
            rs7 rs7Var2 = this.a;
            rs7Var2.y = fu7.k0;
            rs7Var2.e(pf6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(qs6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        ol.d3(new qkc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ve4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

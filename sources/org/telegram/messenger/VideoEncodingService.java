package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements fq7 {
    public static VideoEncodingService e;
    public wq7 a;
    public aq6 b;
    public int c;
    public String d;

    public final void a(aq6 aq6Var) {
        aq6 aq6Var2 = this.b;
        if (aq6Var2 == aq6Var) {
            return;
        }
        int i = jq7.W1;
        int i2 = jq7.X1;
        int i3 = jq7.Y1;
        if (aq6Var2 != null) {
            jq7.f(this.c).n(this, i3);
            jq7.f(this.c).n(this, i2);
            jq7.f(this.c).n(this, i);
        }
        if (aq6Var != null) {
            n57 n57Var = aq6Var.a;
            boolean z = n57Var != null && n57.H3(n57Var.k);
            boolean z2 = aq6Var.d;
            wq7 wq7Var = this.a;
            if (z2) {
                wq7Var.k(md6.M0(2131751691, null));
                this.a.d(md6.M0(2131751691, null));
            } else if (z) {
                wq7Var.k(md6.M0(2131745102, null));
                this.a.d(md6.M0(2131745102, null));
            } else {
                wq7Var.k(md6.M0(2131745099, null));
                this.a.d(md6.M0(2131745099, null));
            }
            wq7 wq7Var2 = this.a;
            wq7Var2.n = (byte) 100;
            wq7Var2.o = 0;
            wq7Var2.p = true;
        }
        this.b = aq6Var;
        int i4 = aq6Var.c;
        this.c = i4;
        this.d = aq6Var.a.k.attachPath;
        jq7.f(i4).a(this, i3);
        jq7.f(this.c).a(this, i2);
        jq7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new or7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != jq7.Y1) {
            if (i == jq7.W1 || i == jq7.X1) {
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
            wq7 wq7Var = this.a;
            boolean z = i3 == 0;
            wq7Var.n = (byte) 100;
            wq7Var.o = i3;
            wq7Var.p = z;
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
        new or7(a.b).b(4, null);
        jq7.f(this.c).n(this, jq7.Y1);
        jq7.f(this.c).n(this, jq7.X1);
        jq7.f(this.c).n(this, jq7.W1);
        this.b = null;
        if (i21.a) {
            xc4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        aq6 aq6Var;
        if (e != null || (aq6Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            is7.c();
            wq7 wq7Var = new wq7(a.b, is7.n0);
            this.a = wq7Var;
            wq7Var.F.icon = R.drawable.stat_sys_upload;
            wq7Var.F.when = System.currentTimeMillis();
            wq7 wq7Var2 = this.a;
            wq7Var2.y = is7.n0;
            wq7Var2.e(md6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(aq6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            xc4.g(th, true);
        }
        pm.h3(new fmf(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        xc4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

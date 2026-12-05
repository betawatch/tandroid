package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements nt7 {
    public static VideoEncodingService e;
    public eu7 a;
    public bt6 b;
    public int c;
    public String d;

    public final void a(bt6 bt6Var) {
        bt6 bt6Var2 = this.b;
        if (bt6Var2 == bt6Var) {
            return;
        }
        int i = rt7.W1;
        int i2 = rt7.X1;
        int i3 = rt7.Y1;
        if (bt6Var2 != null) {
            rt7.f(this.c).n(this, i3);
            rt7.f(this.c).n(this, i2);
            rt7.f(this.c).n(this, i);
        }
        if (bt6Var != null) {
            e97 e97Var = bt6Var.a;
            boolean z = e97Var != null && e97.u3(e97Var.k);
            boolean z2 = bt6Var.d;
            eu7 eu7Var = this.a;
            if (z2) {
                eu7Var.k(ag6.M0(2131751725, null));
                this.a.d(ag6.M0(2131751725, null));
            } else if (z) {
                eu7Var.k(ag6.M0(2131745251, null));
                this.a.d(ag6.M0(2131745251, null));
            } else {
                eu7Var.k(ag6.M0(2131745248, null));
                this.a.d(ag6.M0(2131745248, null));
            }
            eu7 eu7Var2 = this.a;
            eu7Var2.n = (byte) 100;
            eu7Var2.o = 0;
            eu7Var2.p = true;
        }
        this.b = bt6Var;
        int i4 = bt6Var.c;
        this.c = i4;
        this.d = bt6Var.a.k.attachPath;
        rt7.f(i4).a(this, i3);
        rt7.f(this.c).a(this, i2);
        rt7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new wu7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != rt7.Y1) {
            if (i == rt7.W1 || i == rt7.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    pl.e3(new fmc(this, c == true ? 1 : 0));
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
            eu7 eu7Var = this.a;
            boolean z = i3 == 0;
            eu7Var.n = (byte) 100;
            eu7Var.o = i3;
            eu7Var.p = z;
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
        new wu7(a.b).b(4, null);
        rt7.f(this.c).n(this, rt7.Y1);
        rt7.f(this.c).n(this, rt7.X1);
        rt7.f(this.c).n(this, rt7.W1);
        this.b = null;
        if (e21.a) {
            ef4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        bt6 bt6Var;
        if (e != null || (bt6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            qv7.c();
            eu7 eu7Var = new eu7(a.b, qv7.k0);
            this.a = eu7Var;
            eu7Var.F.icon = R.drawable.stat_sys_upload;
            eu7Var.F.when = System.currentTimeMillis();
            eu7 eu7Var2 = this.a;
            eu7Var2.y = qv7.k0;
            eu7Var2.e(ag6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(bt6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            ef4.g(th, true);
        }
        pl.e3(new fmc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ef4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

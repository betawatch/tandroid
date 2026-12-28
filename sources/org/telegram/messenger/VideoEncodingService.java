package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements uv7 {
    public static VideoEncodingService e;
    public lw7 a;
    public zu6 b;
    public int c;
    public String d;

    public final void a(zu6 zu6Var) {
        zu6 zu6Var2 = this.b;
        if (zu6Var2 == zu6Var) {
            return;
        }
        int i = yv7.W1;
        int i2 = yv7.X1;
        int i3 = yv7.Y1;
        if (zu6Var2 != null) {
            yv7.f(this.c).n(this, i3);
            yv7.f(this.c).n(this, i2);
            yv7.f(this.c).n(this, i);
        }
        if (zu6Var != null) {
            xa7 xa7Var = zu6Var.a;
            boolean z = xa7Var != null && xa7.G3(xa7Var.k);
            boolean z2 = zu6Var.d;
            lw7 lw7Var = this.a;
            if (z2) {
                lw7Var.k(ki6.M0(2131751691, null));
                this.a.d(ki6.M0(2131751691, null));
            } else if (z) {
                lw7Var.k(ki6.M0(2131745135, null));
                this.a.d(ki6.M0(2131745135, null));
            } else {
                lw7Var.k(ki6.M0(2131745132, null));
                this.a.d(ki6.M0(2131745132, null));
            }
            lw7 lw7Var2 = this.a;
            lw7Var2.n = (byte) 100;
            lw7Var2.o = 0;
            lw7Var2.p = true;
        }
        this.b = zu6Var;
        int i4 = zu6Var.c;
        this.c = i4;
        this.d = zu6Var.a.k.attachPath;
        yv7.f(i4).a(this, i3);
        yv7.f(this.c).a(this, i2);
        yv7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new dx7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != yv7.Y1) {
            if (i == yv7.W1 || i == yv7.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    nm.h3(new haf(this, c == true ? 1 : 0));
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
            lw7 lw7Var = this.a;
            boolean z = i3 == 0;
            lw7Var.n = (byte) 100;
            lw7Var.o = i3;
            lw7Var.p = z;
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
        new dx7(a.b).b(4, null);
        yv7.f(this.c).n(this, yv7.Y1);
        yv7.f(this.c).n(this, yv7.X1);
        yv7.f(this.c).n(this, yv7.W1);
        this.b = null;
        if (y21.a) {
            tg4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        zu6 zu6Var;
        if (e != null || (zu6Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            xx7.c();
            lw7 lw7Var = new lw7(a.b, xx7.n0);
            this.a = lw7Var;
            lw7Var.F.icon = R.drawable.stat_sys_upload;
            lw7Var.F.when = System.currentTimeMillis();
            lw7 lw7Var2 = this.a;
            lw7Var2.y = xx7.n0;
            lw7Var2.e(ki6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(zu6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        nm.h3(new haf(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        tg4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

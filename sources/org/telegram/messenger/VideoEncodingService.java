package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements ov7 {
    public static VideoEncodingService e;
    public fw7 a;
    public zu6 b;
    public int c;
    public String d;

    public final void a(zu6 zu6Var) {
        zu6 zu6Var2 = this.b;
        if (zu6Var2 == zu6Var) {
            return;
        }
        int i = sv7.W1;
        int i2 = sv7.X1;
        int i3 = sv7.Y1;
        if (zu6Var2 != null) {
            sv7.f(this.c).n(this, i3);
            sv7.f(this.c).n(this, i2);
            sv7.f(this.c).n(this, i);
        }
        if (zu6Var != null) {
            bb7 bb7Var = zu6Var.a;
            boolean z = bb7Var != null && bb7.v3(bb7Var.k);
            boolean z2 = zu6Var.d;
            fw7 fw7Var = this.a;
            if (z2) {
                fw7Var.k(ii6.M0(2131751727, null));
                this.a.d(ii6.M0(2131751727, null));
            } else if (z) {
                fw7Var.k(ii6.M0(2131745213, null));
                this.a.d(ii6.M0(2131745213, null));
            } else {
                fw7Var.k(ii6.M0(2131745210, null));
                this.a.d(ii6.M0(2131745210, null));
            }
            fw7 fw7Var2 = this.a;
            fw7Var2.n = (byte) 100;
            fw7Var2.o = 0;
            fw7Var2.p = true;
        }
        this.b = zu6Var;
        int i4 = zu6Var.c;
        this.c = i4;
        this.d = zu6Var.a.k.attachPath;
        sv7.f(i4).a(this, i3);
        sv7.f(this.c).a(this, i2);
        sv7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new xw7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != sv7.Y1) {
            if (i == sv7.W1 || i == sv7.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    bm.f3(new apc(this, c == true ? 1 : 0));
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
            fw7 fw7Var = this.a;
            boolean z = i3 == 0;
            fw7Var.n = (byte) 100;
            fw7Var.o = i3;
            fw7Var.p = z;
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
        new xw7(a.b).b(4, null);
        sv7.f(this.c).n(this, sv7.Y1);
        sv7.f(this.c).n(this, sv7.X1);
        sv7.f(this.c).n(this, sv7.W1);
        this.b = null;
        if (o21.a) {
            cg4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        zu6 zu6Var;
        if (e != null || (zu6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            qx7.c();
            fw7 fw7Var = new fw7(a.b, qx7.k0);
            this.a = fw7Var;
            fw7Var.F.icon = R.drawable.stat_sys_upload;
            fw7Var.F.when = System.currentTimeMillis();
            fw7 fw7Var2 = this.a;
            fw7Var2.y = qx7.k0;
            fw7Var2.e(ii6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(zu6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
        bm.f3(new apc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        cg4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

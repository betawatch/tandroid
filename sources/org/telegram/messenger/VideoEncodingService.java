package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements kv7 {
    public static VideoEncodingService e;
    public bw7 a;
    public vu6 b;
    public int c;
    public String d;

    public final void a(vu6 vu6Var) {
        vu6 vu6Var2 = this.b;
        if (vu6Var2 == vu6Var) {
            return;
        }
        int i = ov7.W1;
        int i2 = ov7.X1;
        int i3 = ov7.Y1;
        if (vu6Var2 != null) {
            ov7.f(this.c).n(this, i3);
            ov7.f(this.c).n(this, i2);
            ov7.f(this.c).n(this, i);
        }
        if (vu6Var != null) {
            xa7 xa7Var = vu6Var.a;
            boolean z = xa7Var != null && xa7.v3(xa7Var.k);
            boolean z2 = vu6Var.d;
            bw7 bw7Var = this.a;
            if (z2) {
                bw7Var.k(fi6.M0(2131751727, null));
                this.a.d(fi6.M0(2131751727, null));
            } else if (z) {
                bw7Var.k(fi6.M0(2131745213, null));
                this.a.d(fi6.M0(2131745213, null));
            } else {
                bw7Var.k(fi6.M0(2131745210, null));
                this.a.d(fi6.M0(2131745210, null));
            }
            bw7 bw7Var2 = this.a;
            bw7Var2.n = (byte) 100;
            bw7Var2.o = 0;
            bw7Var2.p = true;
        }
        this.b = vu6Var;
        int i4 = vu6Var.c;
        this.c = i4;
        this.d = vu6Var.a.k.attachPath;
        ov7.f(i4).a(this, i3);
        ov7.f(this.c).a(this, i2);
        ov7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new tw7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != ov7.Y1) {
            if (i == ov7.W1 || i == ov7.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    bm.f3(new roc(this, c == true ? 1 : 0));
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
            bw7 bw7Var = this.a;
            boolean z = i3 == 0;
            bw7Var.n = (byte) 100;
            bw7Var.o = i3;
            bw7Var.p = z;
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
        new tw7(a.b).b(4, null);
        ov7.f(this.c).n(this, ov7.Y1);
        ov7.f(this.c).n(this, ov7.X1);
        ov7.f(this.c).n(this, ov7.W1);
        this.b = null;
        if (o21.a) {
            zf4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        vu6 vu6Var;
        if (e != null || (vu6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            mx7.c();
            bw7 bw7Var = new bw7(a.b, mx7.k0);
            this.a = bw7Var;
            bw7Var.F.icon = R.drawable.stat_sys_upload;
            bw7Var.F.when = System.currentTimeMillis();
            bw7 bw7Var2 = this.a;
            bw7Var2.y = mx7.k0;
            bw7Var2.e(fi6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(vu6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        bm.f3(new roc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zf4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

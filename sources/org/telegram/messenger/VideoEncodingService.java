package org.telegram.messenger;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class VideoEncodingService extends Service implements r18 {
    public static VideoEncodingService e;
    public i28 a;
    public u07 b;
    public int c;
    public String d;

    public final void a(u07 u07Var) {
        u07 u07Var2 = this.b;
        if (u07Var2 == u07Var) {
            return;
        }
        int i = v18.W1;
        int i2 = v18.X1;
        int i3 = v18.Y1;
        if (u07Var2 != null) {
            v18.f(this.c).n(this, i3);
            v18.f(this.c).n(this, i2);
            v18.f(this.c).n(this, i);
        }
        if (u07Var != null) {
            ug7 ug7Var = u07Var.a;
            boolean z = ug7Var != null && ug7.y3(ug7Var.k);
            boolean z2 = u07Var.d;
            i28 i28Var = this.a;
            if (z2) {
                i28Var.k(on6.M0(2131751727, null));
                this.a.d(on6.M0(2131751727, null));
            } else if (z) {
                i28Var.k(on6.M0(2131745177, null));
                this.a.d(on6.M0(2131745177, null));
            } else {
                i28Var.k(on6.M0(2131745174, null));
                this.a.d(on6.M0(2131745174, null));
            }
            i28 i28Var2 = this.a;
            i28Var2.n = (byte) 100;
            i28Var2.o = 0;
            i28Var2.p = true;
        }
        this.b = u07Var;
        int i4 = u07Var.c;
        this.c = i4;
        this.d = u07Var.a.k.attachPath;
        v18.f(i4).a(this, i3);
        v18.f(this.c).a(this, i2);
        v18.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new a38(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        char c = 1;
        if (i != v18.Y1) {
            if (i == v18.W1 || i == v18.X1) {
                String str3 = (String) objArr[0];
                if (i2 == this.c && (str = this.d) != null && str.equals(str3)) {
                    cm.f3(new fyc(this, c == true ? 1 : 0));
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
            i28 i28Var = this.a;
            boolean z = i3 == 0;
            i28Var.n = (byte) 100;
            i28Var.o = i3;
            i28Var.p = z;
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
        new a38(a.b).b(4, null);
        v18.f(this.c).n(this, v18.Y1);
        v18.f(this.c).n(this, v18.X1);
        v18.f(this.c).n(this, v18.W1);
        this.b = null;
        if (g31.a) {
            pj4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        u07 u07Var;
        if (e != null || (u07Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            t38.c();
            i28 i28Var = new i28(a.b, t38.n0);
            this.a = i28Var;
            i28Var.F.icon = R.drawable.stat_sys_upload;
            i28Var.F.when = System.currentTimeMillis();
            i28 i28Var2 = this.a;
            i28Var2.y = t38.n0;
            i28Var2.e(on6.M0(org.telegram.messenger.beta.R.string.AppName, null));
        }
        a(u07Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        cm.f3(new fyc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        pj4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

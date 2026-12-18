package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements r18 {
    public i28 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        v18.e().a(this, v18.G5);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != v18.F5) {
            if (i == v18.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
                stopSelf();
                return;
            }
            return;
        }
        String str2 = this.b;
        if (str2 == null || !str2.equals((String) objArr[0])) {
            return;
        }
        float floatValue = ((Float) objArr[1]).floatValue();
        this.c = floatValue;
        i28 i28Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        i28Var.n = (byte) 100;
        i28Var.o = round;
        i28Var.p = z;
        try {
            new a38(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Exception unused) {
        }
        new a38(a.b).b(33, null);
        v18.e().n(this, v18.G5);
        v18.f(this.d).n(this, v18.F5);
        if (g31.a) {
            pj4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = v18.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", ztc.w0);
        this.d = intExtra;
        if (!ztc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                v18.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                v18.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (g31.a) {
            pj4.b("start upload story");
        }
        if (this.a == null) {
            t38.c();
            i28 i28Var = new i28(a.b, null);
            this.a = i28Var;
            i28Var.F.icon = R.drawable.stat_sys_upload;
            i28Var.F.when = System.currentTimeMillis();
            i28 i28Var2 = this.a;
            i28Var2.y = t38.n0;
            i28Var2.e(on6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(on6.M0(2131743972, null));
            this.a.d(on6.M0(2131743972, null));
        }
        this.c = 0.0f;
        i28 i28Var3 = this.a;
        i28Var3.n = (byte) 100;
        i28Var3.o = 0;
        i28Var3.p = false;
        try {
            startForeground(33, i28Var3.b());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        try {
            new a38(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            pj4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        pj4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements zu7 {
    public qv7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        dv7.e().a(this, dv7.G5);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != dv7.F5) {
            if (i == dv7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        qv7 qv7Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        qv7Var.n = (byte) 100;
        qv7Var.o = round;
        qv7Var.p = z;
        try {
            new iw7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            mf4.g(th, true);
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
        new iw7(a.b).b(33, null);
        dv7.e().n(this, dv7.G5);
        dv7.f(this.d).n(this, dv7.F5);
        if (o21.a) {
            mf4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = dv7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", njc.t0);
        this.d = intExtra;
        if (!njc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                dv7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                dv7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (o21.a) {
            mf4.b("start upload story");
        }
        if (this.a == null) {
            cx7.c();
            qv7 qv7Var = new qv7(a.b, null);
            this.a = qv7Var;
            qv7Var.F.icon = R.drawable.stat_sys_upload;
            qv7Var.F.when = System.currentTimeMillis();
            qv7 qv7Var2 = this.a;
            qv7Var2.y = cx7.k0;
            qv7Var2.e(kh6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(kh6.M0(2131744038, null));
            this.a.d(kh6.M0(2131744038, null));
        }
        this.c = 0.0f;
        qv7 qv7Var3 = this.a;
        qv7Var3.n = (byte) 100;
        qv7Var3.o = 0;
        qv7Var3.p = false;
        try {
            startForeground(33, qv7Var3.b());
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        try {
            new iw7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            mf4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        mf4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

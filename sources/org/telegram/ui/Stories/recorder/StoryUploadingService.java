package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements nv7 {
    public ew7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        rv7.e().a(this, rv7.G5);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != rv7.F5) {
            if (i == rv7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        ew7 ew7Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        ew7Var.n = (byte) 100;
        ew7Var.o = round;
        ew7Var.p = z;
        try {
            new ww7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            bg4.g(th, true);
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
        new ww7(a.b).b(33, null);
        rv7.e().n(this, rv7.G5);
        rv7.f(this.d).n(this, rv7.F5);
        if (o21.a) {
            bg4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = rv7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", dlc.t0);
        this.d = intExtra;
        if (!dlc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                rv7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                rv7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (o21.a) {
            bg4.b("start upload story");
        }
        if (this.a == null) {
            px7.c();
            ew7 ew7Var = new ew7(a.b, null);
            this.a = ew7Var;
            ew7Var.F.icon = R.drawable.stat_sys_upload;
            ew7Var.F.when = System.currentTimeMillis();
            ew7 ew7Var2 = this.a;
            ew7Var2.y = px7.k0;
            ew7Var2.e(hi6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(hi6.M0(2131744008, null));
            this.a.d(hi6.M0(2131744008, null));
        }
        this.c = 0.0f;
        ew7 ew7Var3 = this.a;
        ew7Var3.n = (byte) 100;
        ew7Var3.o = 0;
        ew7Var3.p = false;
        try {
            startForeground(33, ew7Var3.b());
        } catch (Throwable th) {
            bg4.g(th, true);
        }
        try {
            new ww7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            bg4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        bg4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

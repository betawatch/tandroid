package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements ov7 {
    public fw7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        sv7.e().a(this, sv7.G5);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != sv7.F5) {
            if (i == sv7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        fw7 fw7Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        fw7Var.n = (byte) 100;
        fw7Var.o = round;
        fw7Var.p = z;
        try {
            new xw7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            cg4.g(th, true);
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
        new xw7(a.b).b(33, null);
        sv7.e().n(this, sv7.G5);
        sv7.f(this.d).n(this, sv7.F5);
        if (o21.a) {
            cg4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = sv7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", glc.t0);
        this.d = intExtra;
        if (!glc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                sv7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                sv7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (o21.a) {
            cg4.b("start upload story");
        }
        if (this.a == null) {
            qx7.c();
            fw7 fw7Var = new fw7(a.b, null);
            this.a = fw7Var;
            fw7Var.F.icon = R.drawable.stat_sys_upload;
            fw7Var.F.when = System.currentTimeMillis();
            fw7 fw7Var2 = this.a;
            fw7Var2.y = qx7.k0;
            fw7Var2.e(ii6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(ii6.M0(2131744008, null));
            this.a.d(ii6.M0(2131744008, null));
        }
        this.c = 0.0f;
        fw7 fw7Var3 = this.a;
        fw7Var3.n = (byte) 100;
        fw7Var3.o = 0;
        fw7Var3.p = false;
        try {
            startForeground(33, fw7Var3.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
        try {
            new xw7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            cg4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        cg4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

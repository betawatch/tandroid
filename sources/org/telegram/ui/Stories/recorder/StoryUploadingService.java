package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements m28 {
    public d38 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        q28.e().a(this, q28.K5);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != q28.J5) {
            if (i == q28.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        d38 d38Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        d38Var.n = (byte) 100;
        d38Var.o = round;
        d38Var.p = z;
        try {
            new v38(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            lk4.g(th, true);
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
        new v38(a.b).b(33, null);
        q28.e().n(this, q28.K5);
        q28.f(this.d).n(this, q28.J5);
        if (z31.a) {
            lk4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = q28.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", aee.w0);
        this.d = intExtra;
        if (!aee.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                q28.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                q28.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (z31.a) {
            lk4.b("start upload story");
        }
        if (this.a == null) {
            o48.c();
            d38 d38Var = new d38(a.b, null);
            this.a = d38Var;
            d38Var.F.icon = R.drawable.stat_sys_upload;
            d38Var.F.when = System.currentTimeMillis();
            d38 d38Var2 = this.a;
            d38Var2.y = o48.n0;
            d38Var2.e(oo6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(oo6.M0(2131743901, null));
            this.a.d(oo6.M0(2131743901, null));
        }
        this.c = 0.0f;
        d38 d38Var3 = this.a;
        d38Var3.n = (byte) 100;
        d38Var3.o = 0;
        d38Var3.p = false;
        try {
            startForeground(33, d38Var3.b());
        } catch (Throwable th) {
            lk4.g(th, true);
        }
        try {
            new v38(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            lk4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        lk4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

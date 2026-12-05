package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements nt7 {
    public eu7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        rt7.e().a(this, rt7.G5);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != rt7.F5) {
            if (i == rt7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        eu7 eu7Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        eu7Var.n = (byte) 100;
        eu7Var.o = round;
        eu7Var.p = z;
        try {
            new wu7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            ef4.g(th, true);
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
        new wu7(a.b).b(33, null);
        rt7.e().n(this, rt7.G5);
        rt7.f(this.d).n(this, rt7.F5);
        if (e21.a) {
            ef4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = rt7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", nic.t0);
        this.d = intExtra;
        if (!nic.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                rt7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                rt7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (e21.a) {
            ef4.b("start upload story");
        }
        if (this.a == null) {
            qv7.c();
            eu7 eu7Var = new eu7(a.b, null);
            this.a = eu7Var;
            eu7Var.F.icon = R.drawable.stat_sys_upload;
            eu7Var.F.when = System.currentTimeMillis();
            eu7 eu7Var2 = this.a;
            eu7Var2.y = qv7.k0;
            eu7Var2.e(ag6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(ag6.M0(2131744046, null));
            this.a.d(ag6.M0(2131744046, null));
        }
        this.c = 0.0f;
        eu7 eu7Var3 = this.a;
        eu7Var3.n = (byte) 100;
        eu7Var3.o = 0;
        eu7Var3.p = false;
        try {
            startForeground(33, eu7Var3.b());
        } catch (Throwable th) {
            ef4.g(th, true);
        }
        try {
            new wu7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            ef4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ef4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

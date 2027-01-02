package org.telegram.ui.Stories.recorder;

import android.R;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class StoryUploadingService extends Service implements fq7 {
    public wq7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        jq7.e().a(this, jq7.K5);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i != jq7.J5) {
            if (i == jq7.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        wq7 wq7Var = this.a;
        int round = Math.round(floatValue * 100.0f);
        boolean z = this.c <= 0.0f;
        wq7Var.n = (byte) 100;
        wq7Var.o = round;
        wq7Var.p = z;
        try {
            new or7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th) {
            xc4.g(th, true);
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
        new or7(a.b).b(33, null);
        jq7.e().n(this, jq7.K5);
        jq7.f(this.d).n(this, jq7.J5);
        if (i21.a) {
            xc4.b("upload story destroy");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = jq7.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", yhf.w0);
        this.d = intExtra;
        if (!yhf.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                jq7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                jq7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (i21.a) {
            xc4.b("start upload story");
        }
        if (this.a == null) {
            is7.c();
            wq7 wq7Var = new wq7(a.b, null);
            this.a = wq7Var;
            wq7Var.F.icon = R.drawable.stat_sys_upload;
            wq7Var.F.when = System.currentTimeMillis();
            wq7 wq7Var2 = this.a;
            wq7Var2.y = is7.n0;
            wq7Var2.e(md6.M0(org.telegram.messenger.beta.R.string.AppName, null));
            this.a.k(md6.M0(2131743803, null));
            this.a.d(md6.M0(2131743803, null));
        }
        this.c = 0.0f;
        wq7 wq7Var3 = this.a;
        wq7Var3.n = (byte) 100;
        wq7Var3.o = 0;
        wq7Var3.p = false;
        try {
            startForeground(33, wq7Var3.b());
        } catch (Throwable th) {
            xc4.g(th, true);
        }
        try {
            new or7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            xc4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        xc4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

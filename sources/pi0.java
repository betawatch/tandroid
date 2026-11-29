// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pi0 {
    public static pi0 m;
    public String a;
    public int b;
    public String c;
    public String d;
    public long e;
    public String f;
    public boolean h;
    public boolean j;
    public float k;
    public HttpGetFileTask l;
    public boolean g = true;
    public final ni0 i = new ni0(this, (byte) 0);

    public pi0() {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("beta", 0);
        this.a = sharedPreferences.getString("version", null);
        this.b = sharedPreferences.getInt("versionCode", 0);
        this.c = sharedPreferences.getString("changelog", null);
        this.d = sharedPreferences.getString("path", null);
        this.e = sharedPreferences.getLong("lastCheck", 0L);
        if (d() >= this.b || !(TextUtils.isEmpty(this.d) || new File(this.d).exists())) {
            this.a = null;
            this.b = 0;
            this.d = null;
            this.c = null;
            this.e = 0L;
            f();
        }
    }

    public static String c() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionName;
        } catch (Exception e) {
            fd4.g(e, true);
            return "";
        }
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            fd4.g(e, true);
            return 0;
        }
    }

    public static pi0 e() {
        pi0 pi0Var = m;
        if (pi0Var != null) {
            return pi0Var;
        }
        pi0 pi0Var2 = new pi0();
        m = pi0Var2;
        return pi0Var2;
    }

    public final void a(Runnable runnable, boolean z) {
        long j;
        if (this.h) {
            return;
        }
        if (this.g) {
            z = true;
        }
        if (!z) {
            long currentTimeMillis = System.currentTimeMillis() - this.e;
            if (a.x) {
                j = 86400000;
            } else {
                boolean z2 = f21.a;
                j = 1200000;
            }
            if (currentTimeMillis < j) {
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        this.h = true;
        this.g = false;
        new ik5(new y0(this, runnable, (byte) 4)).execute("null");
    }

    public final void b(boolean z) {
        if (this.j || !TextUtils.isEmpty(this.d)) {
            return;
        }
        final byte b = 1;
        this.j = true;
        this.k = 0.0f;
        final byte b2 = 0;
        op7.e().k(op7.U4, new Object[0]);
        if (!TextUtils.isEmpty(this.f)) {
            HttpGetFileTask overrideExtension = new HttpGetFileTask(new rfc(this) { // from class: oi0
                public final /* synthetic */ pi0 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b2;
                    pi0 pi0Var = this.b;
                    switch (b3) {
                        case 0:
                            hm.c3(new x30(pi0Var, (File) obj, (byte) 7));
                            break;
                        default:
                            pi0Var.k = ((Float) obj).floatValue();
                            op7.e().k(op7.U4, new Object[0]);
                            break;
                    }
                }
            }, new rfc(this) { // from class: oi0
                public final /* synthetic */ pi0 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b;
                    pi0 pi0Var = this.b;
                    switch (b3) {
                        case 0:
                            hm.c3(new x30(pi0Var, (File) obj, (byte) 7));
                            break;
                        default:
                            pi0Var.k = ((Float) obj).floatValue();
                            op7.e().k(op7.U4, new Object[0]);
                            break;
                    }
                }
            }).setOverrideExtension("apk");
            this.l = overrideExtension;
            overrideExtension.execute(this.f);
        } else if (z) {
            this.j = false;
        } else {
            a(new ni0(this, (byte) 1), true);
        }
    }

    public final void f() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("beta", 0).edit();
        if (TextUtils.isEmpty(this.a)) {
            edit.remove("version");
        } else {
            edit.putString("version", this.a);
        }
        if (TextUtils.isEmpty(this.c)) {
            edit.remove("changelog");
        } else {
            edit.putString("changelog", this.c);
        }
        int i = this.b;
        if (i == 0) {
            edit.remove("versionCode");
        } else {
            edit.putInt("versionCode", i);
        }
        if (TextUtils.isEmpty(this.d)) {
            edit.remove("path");
        } else {
            edit.putString("path", this.d);
        }
        long j = this.e;
        if (j == 0) {
            edit.remove("lastCheck");
        } else {
            edit.putLong("lastCheck", j);
        }
        edit.apply();
    }
}

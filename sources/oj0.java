// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oj0 {
    public static oj0 m;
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
    public final mj0 i = new mj0(this, (byte) 0);

    public oj0() {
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
            ug4.g(e, true);
            return "";
        }
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            ug4.g(e, true);
            return 0;
        }
    }

    public static oj0 e() {
        oj0 oj0Var = m;
        if (oj0Var != null) {
            return oj0Var;
        }
        oj0 oj0Var2 = new oj0();
        m = oj0Var2;
        return oj0Var2;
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
                boolean z2 = z21.a;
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
        new dp5(new x0(this, runnable, (byte) 5)).execute("https://telegram.org/dl/android/apk-public-beta.json");
    }

    public final void b(boolean z) {
        if (this.j || !TextUtils.isEmpty(this.d)) {
            return;
        }
        final byte b = 1;
        this.j = true;
        this.k = 0.0f;
        final byte b2 = 0;
        ex7.e().k(ex7.a5, new Object[0]);
        if (!TextUtils.isEmpty(this.f)) {
            HttpGetFileTask overrideExtension = new HttpGetFileTask(new ubf(this) { // from class: nj0
                public final /* synthetic */ oj0 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b2;
                    oj0 oj0Var = this.b;
                    switch (b3) {
                        case 0:
                            nm.h3(new j20(oj0Var, (File) obj, (byte) 9));
                            break;
                        default:
                            oj0Var.k = ((Float) obj).floatValue();
                            ex7.e().k(ex7.a5, new Object[0]);
                            break;
                    }
                }
            }, new ubf(this) { // from class: nj0
                public final /* synthetic */ oj0 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b;
                    oj0 oj0Var = this.b;
                    switch (b3) {
                        case 0:
                            nm.h3(new j20(oj0Var, (File) obj, (byte) 9));
                            break;
                        default:
                            oj0Var.k = ((Float) obj).floatValue();
                            ex7.e().k(ex7.a5, new Object[0]);
                            break;
                    }
                }
            }).setOverrideExtension("apk");
            this.l = overrideExtension;
            overrideExtension.execute(this.f);
        } else if (z) {
            this.j = false;
        } else {
            a(new mj0(this, (byte) 1), true);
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

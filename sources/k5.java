// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k5 {
    public static volatile k5[] b = new k5[4];
    public int a;

    public static k5 a(int i) {
        k5 k5Var;
        k5 k5Var2 = b[i];
        if (k5Var2 != null) {
            return k5Var2;
        }
        synchronized (k5.class) {
            k5Var = b[i];
            if (k5Var == null) {
                k5[] k5VarArr = b;
                k5 k5Var3 = new k5();
                k5Var3.a = i;
                k5VarArr[i] = k5Var3;
                k5Var = k5Var3;
            }
        }
        return k5Var;
    }

    public final oj7 b() {
        return oj7.s1(this.a);
    }

    public final uv7 c() {
        return uv7.f(this.a);
    }

    public final SharedPreferences d() {
        return oj7.s1(this.a).Z3;
    }

    public final ilc e() {
        return ilc.h(this.a);
    }
}

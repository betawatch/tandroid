// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

    public final fg7 b() {
        return fg7.s1(this.a);
    }

    public final or7 c() {
        return or7.f(this.a);
    }

    public final SharedPreferences d() {
        return fg7.s1(this.a).X3;
    }

    public final dgc e() {
        return dgc.h(this.a);
    }
}

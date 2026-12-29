// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j5 {
    public static volatile j5[] b = new j5[4];
    public int a;

    public static j5 a(int i) {
        j5 j5Var;
        j5 j5Var2 = b[i];
        if (j5Var2 != null) {
            return j5Var2;
        }
        synchronized (j5.class) {
            j5Var = b[i];
            if (j5Var == null) {
                j5[] j5VarArr = b;
                j5 j5Var3 = new j5();
                j5Var3.a = i;
                j5VarArr[i] = j5Var3;
                j5Var = j5Var3;
            }
        }
        return j5Var;
    }

    public final mk7 b() {
        return mk7.w1(this.a);
    }

    public final ex7 c() {
        return ex7.f(this.a);
    }

    public final SharedPreferences d() {
        return mk7.w1(this.a).c4;
    }

    public final t9f e() {
        return t9f.h(this.a);
    }
}

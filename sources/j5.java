// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    public final gj7 b() {
        return gj7.w1(this.a);
    }

    public final yv7 c() {
        return yv7.f(this.a);
    }

    public final SharedPreferences d() {
        return gj7.w1(this.a).c4;
    }

    public final b6f e() {
        return b6f.h(this.a);
    }
}

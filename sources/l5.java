// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l5 {
    public static volatile l5[] b = new l5[4];
    public int a;

    public static l5 a(int i) {
        l5 l5Var;
        l5 l5Var2 = b[i];
        if (l5Var2 != null) {
            return l5Var2;
        }
        synchronized (l5.class) {
            l5Var = b[i];
            if (l5Var == null) {
                l5[] l5VarArr = b;
                l5 l5Var3 = new l5();
                l5Var3.a = i;
                l5VarArr[i] = l5Var3;
                l5Var = l5Var3;
            }
        }
        return l5Var;
    }

    public final gg7 b() {
        return gg7.w1(this.a);
    }

    public final ws7 c() {
        return ws7.f(this.a);
    }

    public final SharedPreferences d() {
        return gg7.w1(this.a).c4;
    }

    public final zhf e() {
        return zhf.h(this.a);
    }
}

// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    public final rd7 b() {
        return rd7.w1(this.a);
    }

    public final jq7 c() {
        return jq7.f(this.a);
    }

    public final SharedPreferences d() {
        return rd7.w1(this.a).c4;
    }

    public final yhf e() {
        return yhf.h(this.a);
    }
}

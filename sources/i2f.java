// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class i2f {
    public static boolean a(ac8 ac8Var, ac8 ac8Var2) {
        if (ac8Var == null) {
            if (ac8Var2 == null) {
                return true;
            }
        } else if (ac8Var2 != null) {
            String str = ac8Var.d;
            String str2 = ac8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(ac8Var.a), Objects.toString(ac8Var2.a)) && Objects.equals(ac8Var.c, ac8Var2.c) && Boolean.valueOf(ac8Var.e).equals(Boolean.valueOf(ac8Var2.e)) && Boolean.valueOf(ac8Var.f).equals(Boolean.valueOf(ac8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ac8 ac8Var) {
        if (ac8Var == null) {
            return 0;
        }
        String str = ac8Var.d;
        return str != null ? str.hashCode() : Objects.hash(ac8Var.a, ac8Var.c, Boolean.valueOf(ac8Var.e), Boolean.valueOf(ac8Var.f));
    }
}

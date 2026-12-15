// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class q6f {
    public static boolean a(of8 of8Var, of8 of8Var2) {
        if (of8Var == null) {
            if (of8Var2 == null) {
                return true;
            }
        } else if (of8Var2 != null) {
            String str = of8Var.d;
            String str2 = of8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(of8Var.a), Objects.toString(of8Var2.a)) && Objects.equals(of8Var.c, of8Var2.c) && Boolean.valueOf(of8Var.e).equals(Boolean.valueOf(of8Var2.e)) && Boolean.valueOf(of8Var.f).equals(Boolean.valueOf(of8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(of8 of8Var) {
        if (of8Var == null) {
            return 0;
        }
        String str = of8Var.d;
        return str != null ? str.hashCode() : Objects.hash(of8Var.a, of8Var.c, Boolean.valueOf(of8Var.e), Boolean.valueOf(of8Var.f));
    }
}

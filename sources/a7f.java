// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class a7f {
    public static boolean a(rf8 rf8Var, rf8 rf8Var2) {
        if (rf8Var == null) {
            if (rf8Var2 == null) {
                return true;
            }
        } else if (rf8Var2 != null) {
            String str = rf8Var.d;
            String str2 = rf8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(rf8Var.a), Objects.toString(rf8Var2.a)) && Objects.equals(rf8Var.c, rf8Var2.c) && Boolean.valueOf(rf8Var.e).equals(Boolean.valueOf(rf8Var2.e)) && Boolean.valueOf(rf8Var.f).equals(Boolean.valueOf(rf8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(rf8 rf8Var) {
        if (rf8Var == null) {
            return 0;
        }
        String str = rf8Var.d;
        return str != null ? str.hashCode() : Objects.hash(rf8Var.a, rf8Var.c, Boolean.valueOf(rf8Var.e), Boolean.valueOf(rf8Var.f));
    }
}

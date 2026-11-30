// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lye {
    public static boolean a(z88 z88Var, z88 z88Var2) {
        if (z88Var == null) {
            if (z88Var2 == null) {
                return true;
            }
        } else if (z88Var2 != null) {
            String str = z88Var.d;
            String str2 = z88Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(z88Var.a), Objects.toString(z88Var2.a)) && Objects.equals(z88Var.c, z88Var2.c) && Boolean.valueOf(z88Var.e).equals(Boolean.valueOf(z88Var2.e)) && Boolean.valueOf(z88Var.f).equals(Boolean.valueOf(z88Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(z88 z88Var) {
        if (z88Var == null) {
            return 0;
        }
        String str = z88Var.d;
        return str != null ? str.hashCode() : Objects.hash(z88Var.a, z88Var.c, Boolean.valueOf(z88Var.e), Boolean.valueOf(z88Var.f));
    }
}

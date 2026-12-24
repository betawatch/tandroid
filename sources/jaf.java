// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class jaf {
    public static boolean a(ih8 ih8Var, ih8 ih8Var2) {
        if (ih8Var == null) {
            if (ih8Var2 == null) {
                return true;
            }
        } else if (ih8Var2 != null) {
            String str = ih8Var.d;
            String str2 = ih8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(ih8Var.a), Objects.toString(ih8Var2.a)) && Objects.equals(ih8Var.c, ih8Var2.c) && Boolean.valueOf(ih8Var.e).equals(Boolean.valueOf(ih8Var2.e)) && Boolean.valueOf(ih8Var.f).equals(Boolean.valueOf(ih8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ih8 ih8Var) {
        if (ih8Var == null) {
            return 0;
        }
        String str = ih8Var.d;
        return str != null ? str.hashCode() : Objects.hash(ih8Var.a, ih8Var.c, Boolean.valueOf(ih8Var.e), Boolean.valueOf(ih8Var.f));
    }
}

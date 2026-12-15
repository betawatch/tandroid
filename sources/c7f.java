// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class c7f {
    public static boolean a(sf8 sf8Var, sf8 sf8Var2) {
        if (sf8Var == null) {
            if (sf8Var2 == null) {
                return true;
            }
        } else if (sf8Var2 != null) {
            String str = sf8Var.d;
            String str2 = sf8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(sf8Var.a), Objects.toString(sf8Var2.a)) && Objects.equals(sf8Var.c, sf8Var2.c) && Boolean.valueOf(sf8Var.e).equals(Boolean.valueOf(sf8Var2.e)) && Boolean.valueOf(sf8Var.f).equals(Boolean.valueOf(sf8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(sf8 sf8Var) {
        if (sf8Var == null) {
            return 0;
        }
        String str = sf8Var.d;
        return str != null ? str.hashCode() : Objects.hash(sf8Var.a, sf8Var.c, Boolean.valueOf(sf8Var.e), Boolean.valueOf(sf8Var.f));
    }
}

// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class l1f {
    public static boolean a(lb8 lb8Var, lb8 lb8Var2) {
        if (lb8Var == null) {
            if (lb8Var2 == null) {
                return true;
            }
        } else if (lb8Var2 != null) {
            String str = lb8Var.d;
            String str2 = lb8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(lb8Var.a), Objects.toString(lb8Var2.a)) && Objects.equals(lb8Var.c, lb8Var2.c) && Boolean.valueOf(lb8Var.e).equals(Boolean.valueOf(lb8Var2.e)) && Boolean.valueOf(lb8Var.f).equals(Boolean.valueOf(lb8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(lb8 lb8Var) {
        if (lb8Var == null) {
            return 0;
        }
        String str = lb8Var.d;
        return str != null ? str.hashCode() : Objects.hash(lb8Var.a, lb8Var.c, Boolean.valueOf(lb8Var.e), Boolean.valueOf(lb8Var.f));
    }
}

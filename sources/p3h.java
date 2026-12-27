// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class p3h {
    public static boolean a(sn8 sn8Var, sn8 sn8Var2) {
        if (sn8Var == null) {
            if (sn8Var2 == null) {
                return true;
            }
        } else if (sn8Var2 != null) {
            String str = sn8Var.d;
            String str2 = sn8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(sn8Var.a), Objects.toString(sn8Var2.a)) && Objects.equals(sn8Var.c, sn8Var2.c) && Boolean.valueOf(sn8Var.e).equals(Boolean.valueOf(sn8Var2.e)) && Boolean.valueOf(sn8Var.f).equals(Boolean.valueOf(sn8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(sn8 sn8Var) {
        if (sn8Var == null) {
            return 0;
        }
        String str = sn8Var.d;
        return str != null ? str.hashCode() : Objects.hash(sn8Var.a, sn8Var.c, Boolean.valueOf(sn8Var.e), Boolean.valueOf(sn8Var.f));
    }
}

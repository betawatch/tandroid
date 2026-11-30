// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class h0f {
    public static boolean a(ga8 ga8Var, ga8 ga8Var2) {
        if (ga8Var == null) {
            if (ga8Var2 == null) {
                return true;
            }
        } else if (ga8Var2 != null) {
            String str = ga8Var.d;
            String str2 = ga8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(ga8Var.a), Objects.toString(ga8Var2.a)) && Objects.equals(ga8Var.c, ga8Var2.c) && Boolean.valueOf(ga8Var.e).equals(Boolean.valueOf(ga8Var2.e)) && Boolean.valueOf(ga8Var.f).equals(Boolean.valueOf(ga8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ga8 ga8Var) {
        if (ga8Var == null) {
            return 0;
        }
        String str = ga8Var.d;
        return str != null ? str.hashCode() : Objects.hash(ga8Var.a, ga8Var.c, Boolean.valueOf(ga8Var.e), Boolean.valueOf(ga8Var.f));
    }
}

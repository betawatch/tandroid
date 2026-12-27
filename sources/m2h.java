// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class m2h {
    public static boolean a(sm8 sm8Var, sm8 sm8Var2) {
        if (sm8Var == null) {
            if (sm8Var2 == null) {
                return true;
            }
        } else if (sm8Var2 != null) {
            String str = sm8Var.d;
            String str2 = sm8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(sm8Var.a), Objects.toString(sm8Var2.a)) && Objects.equals(sm8Var.c, sm8Var2.c) && Boolean.valueOf(sm8Var.e).equals(Boolean.valueOf(sm8Var2.e)) && Boolean.valueOf(sm8Var.f).equals(Boolean.valueOf(sm8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(sm8 sm8Var) {
        if (sm8Var == null) {
            return 0;
        }
        String str = sm8Var.d;
        return str != null ? str.hashCode() : Objects.hash(sm8Var.a, sm8Var.c, Boolean.valueOf(sm8Var.e), Boolean.valueOf(sm8Var.f));
    }
}

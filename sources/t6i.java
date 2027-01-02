// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class t6i {
    public static boolean a(t98 t98Var, t98 t98Var2) {
        if (t98Var == null) {
            if (t98Var2 == null) {
                return true;
            }
        } else if (t98Var2 != null) {
            String str = t98Var.d;
            String str2 = t98Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(t98Var.a), Objects.toString(t98Var2.a)) && Objects.equals(t98Var.c, t98Var2.c) && Boolean.valueOf(t98Var.e).equals(Boolean.valueOf(t98Var2.e)) && Boolean.valueOf(t98Var.f).equals(Boolean.valueOf(t98Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(t98 t98Var) {
        if (t98Var == null) {
            return 0;
        }
        String str = t98Var.d;
        return str != null ? str.hashCode() : Objects.hash(t98Var.a, t98Var.c, Boolean.valueOf(t98Var.e), Boolean.valueOf(t98Var.f));
    }
}

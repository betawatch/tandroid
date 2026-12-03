// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class j2f {
    public static boolean a(bc8 bc8Var, bc8 bc8Var2) {
        if (bc8Var == null) {
            if (bc8Var2 == null) {
                return true;
            }
        } else if (bc8Var2 != null) {
            String str = bc8Var.d;
            String str2 = bc8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(bc8Var.a), Objects.toString(bc8Var2.a)) && Objects.equals(bc8Var.c, bc8Var2.c) && Boolean.valueOf(bc8Var.e).equals(Boolean.valueOf(bc8Var2.e)) && Boolean.valueOf(bc8Var.f).equals(Boolean.valueOf(bc8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(bc8 bc8Var) {
        if (bc8Var == null) {
            return 0;
        }
        String str = bc8Var.d;
        return str != null ? str.hashCode() : Objects.hash(bc8Var.a, bc8Var.c, Boolean.valueOf(bc8Var.e), Boolean.valueOf(bc8Var.f));
    }
}

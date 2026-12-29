// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class hyh {
    public static boolean a(gh8 gh8Var, gh8 gh8Var2) {
        if (gh8Var == null) {
            if (gh8Var2 == null) {
                return true;
            }
        } else if (gh8Var2 != null) {
            String str = gh8Var.d;
            String str2 = gh8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(gh8Var.a), Objects.toString(gh8Var2.a)) && Objects.equals(gh8Var.c, gh8Var2.c) && Boolean.valueOf(gh8Var.e).equals(Boolean.valueOf(gh8Var2.e)) && Boolean.valueOf(gh8Var.f).equals(Boolean.valueOf(gh8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(gh8 gh8Var) {
        if (gh8Var == null) {
            return 0;
        }
        String str = gh8Var.d;
        return str != null ? str.hashCode() : Objects.hash(gh8Var.a, gh8Var.c, Boolean.valueOf(gh8Var.e), Boolean.valueOf(gh8Var.f));
    }
}

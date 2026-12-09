// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class d5f {
    public static boolean a(ve8 ve8Var, ve8 ve8Var2) {
        if (ve8Var == null) {
            if (ve8Var2 == null) {
                return true;
            }
        } else if (ve8Var2 != null) {
            String str = ve8Var.d;
            String str2 = ve8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(ve8Var.a), Objects.toString(ve8Var2.a)) && Objects.equals(ve8Var.c, ve8Var2.c) && Boolean.valueOf(ve8Var.e).equals(Boolean.valueOf(ve8Var2.e)) && Boolean.valueOf(ve8Var.f).equals(Boolean.valueOf(ve8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(ve8 ve8Var) {
        if (ve8Var == null) {
            return 0;
        }
        String str = ve8Var.d;
        return str != null ? str.hashCode() : Objects.hash(ve8Var.a, ve8Var.c, Boolean.valueOf(ve8Var.e), Boolean.valueOf(ve8Var.f));
    }
}

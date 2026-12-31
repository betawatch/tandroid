// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class o6i {
    public static boolean a(kc8 kc8Var, kc8 kc8Var2) {
        if (kc8Var == null) {
            if (kc8Var2 == null) {
                return true;
            }
        } else if (kc8Var2 != null) {
            String str = kc8Var.d;
            String str2 = kc8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(kc8Var.a), Objects.toString(kc8Var2.a)) && Objects.equals(kc8Var.c, kc8Var2.c) && Boolean.valueOf(kc8Var.e).equals(Boolean.valueOf(kc8Var2.e)) && Boolean.valueOf(kc8Var.f).equals(Boolean.valueOf(kc8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(kc8 kc8Var) {
        if (kc8Var == null) {
            return 0;
        }
        String str = kc8Var.d;
        return str != null ? str.hashCode() : Objects.hash(kc8Var.a, kc8Var.c, Boolean.valueOf(kc8Var.e), Boolean.valueOf(kc8Var.f));
    }
}

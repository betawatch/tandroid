// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ajf {
    public static boolean a(wm8 wm8Var, wm8 wm8Var2) {
        if (wm8Var == null) {
            if (wm8Var2 == null) {
                return true;
            }
        } else if (wm8Var2 != null) {
            String str = wm8Var.d;
            String str2 = wm8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(wm8Var.a), Objects.toString(wm8Var2.a)) && Objects.equals(wm8Var.c, wm8Var2.c) && Boolean.valueOf(wm8Var.e).equals(Boolean.valueOf(wm8Var2.e)) && Boolean.valueOf(wm8Var.f).equals(Boolean.valueOf(wm8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(wm8 wm8Var) {
        if (wm8Var == null) {
            return 0;
        }
        String str = wm8Var.d;
        return str != null ? str.hashCode() : Objects.hash(wm8Var.a, wm8Var.c, Boolean.valueOf(wm8Var.e), Boolean.valueOf(wm8Var.f));
    }
}

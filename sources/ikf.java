// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ikf {
    public static boolean a(wn8 wn8Var, wn8 wn8Var2) {
        if (wn8Var == null) {
            if (wn8Var2 == null) {
                return true;
            }
        } else if (wn8Var2 != null) {
            String str = wn8Var.d;
            String str2 = wn8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(wn8Var.a), Objects.toString(wn8Var2.a)) && Objects.equals(wn8Var.c, wn8Var2.c) && Boolean.valueOf(wn8Var.e).equals(Boolean.valueOf(wn8Var2.e)) && Boolean.valueOf(wn8Var.f).equals(Boolean.valueOf(wn8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(wn8 wn8Var) {
        if (wn8Var == null) {
            return 0;
        }
        String str = wn8Var.d;
        return str != null ? str.hashCode() : Objects.hash(wn8Var.a, wn8Var.c, Boolean.valueOf(wn8Var.e), Boolean.valueOf(wn8Var.f));
    }
}

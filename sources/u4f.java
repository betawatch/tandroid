// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class u4f {
    public static boolean a(me8 me8Var, me8 me8Var2) {
        if (me8Var == null) {
            if (me8Var2 == null) {
                return true;
            }
        } else if (me8Var2 != null) {
            String str = me8Var.d;
            String str2 = me8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(me8Var.a), Objects.toString(me8Var2.a)) && Objects.equals(me8Var.c, me8Var2.c) && Boolean.valueOf(me8Var.e).equals(Boolean.valueOf(me8Var2.e)) && Boolean.valueOf(me8Var.f).equals(Boolean.valueOf(me8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(me8 me8Var) {
        if (me8Var == null) {
            return 0;
        }
        String str = me8Var.d;
        return str != null ? str.hashCode() : Objects.hash(me8Var.a, me8Var.c, Boolean.valueOf(me8Var.e), Boolean.valueOf(me8Var.f));
    }
}

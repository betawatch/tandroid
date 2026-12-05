// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class e4f {
    public static boolean a(jd8 jd8Var, jd8 jd8Var2) {
        if (jd8Var == null) {
            if (jd8Var2 == null) {
                return true;
            }
        } else if (jd8Var2 != null) {
            String str = jd8Var.d;
            String str2 = jd8Var2.d;
            return (str == null && str2 == null) ? Objects.equals(Objects.toString(jd8Var.a), Objects.toString(jd8Var2.a)) && Objects.equals(jd8Var.c, jd8Var2.c) && Boolean.valueOf(jd8Var.e).equals(Boolean.valueOf(jd8Var2.e)) && Boolean.valueOf(jd8Var.f).equals(Boolean.valueOf(jd8Var2.f)) : Objects.equals(str, str2);
        }
        return false;
    }

    public static int b(jd8 jd8Var) {
        if (jd8Var == null) {
            return 0;
        }
        String str = jd8Var.d;
        return str != null ? str.hashCode() : Objects.hash(jd8Var.a, jd8Var.c, Boolean.valueOf(jd8Var.e), Boolean.valueOf(jd8Var.f));
    }
}

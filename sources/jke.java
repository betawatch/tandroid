// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class jke {
    public static hz2 a(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        if (ov5.a(hz2Var.getKey(), iz2Var)) {
            return hz2Var;
        }
        return null;
    }

    public static jz2 b(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        return ov5.a(hz2Var.getKey(), iz2Var) ? x44.a : hz2Var;
    }

    public static jz2 c(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        return jz2Var == x44.a ? hz2Var : (jz2) jz2Var.fold(hz2Var, new no2((byte) 1));
    }
}

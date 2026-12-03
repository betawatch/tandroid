// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class kke {
    public static hz2 a(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        if (pv5.a(hz2Var.getKey(), iz2Var)) {
            return hz2Var;
        }
        return null;
    }

    public static jz2 b(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        return pv5.a(hz2Var.getKey(), iz2Var) ? x44.a : hz2Var;
    }

    public static jz2 c(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        return jz2Var == x44.a ? hz2Var : (jz2) jz2Var.fold(hz2Var, new no2((byte) 1));
    }
}

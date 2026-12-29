// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ghh {
    public static hz2 a(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        if (vy5.a(hz2Var.getKey(), iz2Var)) {
            return hz2Var;
        }
        return null;
    }

    public static jz2 b(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        return vy5.a(hz2Var.getKey(), iz2Var) ? a64.a : hz2Var;
    }

    public static jz2 c(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        return jz2Var == a64.a ? hz2Var : (jz2) jz2Var.fold(hz2Var, new uo2((byte) 1));
    }
}

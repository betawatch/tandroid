// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ewe {
    public static final void a(qy2 qy2Var) {
        hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
        if (hy5Var != null && !hy5Var.isActive()) {
            throw hy5Var.getCancellationException();
        }
    }

    public static final hy5 b(qy2 qy2Var) {
        hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
        if (hy5Var != null) {
            return hy5Var;
        }
        b95.h(qy2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final lq3 c(hy5 hy5Var, boolean z, ly5 ly5Var) {
        return hy5Var instanceof vy5 ? ((vy5) hy5Var).z(z, ly5Var) : hy5Var.invokeOnCompletion(ly5Var.k(), z, new ky5(1, ly5Var, ly5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

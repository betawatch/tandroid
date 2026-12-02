// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class fwe {
    public static final void a(qy2 qy2Var) {
        gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
        if (gy5Var != null && !gy5Var.isActive()) {
            throw gy5Var.getCancellationException();
        }
    }

    public static final gy5 b(qy2 qy2Var) {
        gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
        if (gy5Var != null) {
            return gy5Var;
        }
        a95.h(qy2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final kq3 c(gy5 gy5Var, boolean z, ky5 ky5Var) {
        return gy5Var instanceof uy5 ? ((uy5) gy5Var).z(z, ky5Var) : gy5Var.invokeOnCompletion(ky5Var.k(), z, new jy5(1, ky5Var, ky5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

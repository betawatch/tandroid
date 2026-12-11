// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class nze {
    public static final void a(qz2 qz2Var) {
        t06 t06Var = (t06) qz2Var.get(cl5.c);
        if (t06Var != null && !t06Var.isActive()) {
            throw t06Var.getCancellationException();
        }
    }

    public static final t06 b(qz2 qz2Var) {
        t06 t06Var = (t06) qz2Var.get(cl5.c);
        if (t06Var != null) {
            return t06Var;
        }
        pb5.i(qz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final nr3 c(t06 t06Var, boolean z, x06 x06Var) {
        return t06Var instanceof h16 ? ((h16) t06Var).z(z, x06Var) : t06Var.invokeOnCompletion(x06Var.k(), z, new w06(1, x06Var, x06.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

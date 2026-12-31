// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class s1i {
    public static final void a(ux2 ux2Var) {
        xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
        if (xy5Var != null && !xy5Var.isActive()) {
            throw xy5Var.getCancellationException();
        }
    }

    public static final xy5 b(ux2 ux2Var) {
        xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
        if (xy5Var != null) {
            return xy5Var;
        }
        c85.j(ux2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final er3 c(xy5 xy5Var, boolean z, bz5 bz5Var) {
        return xy5Var instanceof lz5 ? ((lz5) xy5Var).z(z, bz5Var) : xy5Var.invokeOnCompletion(bz5Var.k(), z, new az5(1, bz5Var, bz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

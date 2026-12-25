// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ief {
    public static final void a(i23 i23Var) {
        e86 e86Var = (e86) i23Var.get(zt7.b);
        if (e86Var != null && !e86Var.isActive()) {
            throw e86Var.getCancellationException();
        }
    }

    public static final e86 b(i23 i23Var) {
        e86 e86Var = (e86) i23Var.get(zt7.b);
        if (e86Var != null) {
            return e86Var;
        }
        bf5.j(i23Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final yv3 c(e86 e86Var, boolean z, i86 i86Var) {
        return e86Var instanceof s86 ? ((s86) e86Var).z(z, i86Var) : e86Var.invokeOnCompletion(i86Var.k(), z, new h86(1, i86Var, i86.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

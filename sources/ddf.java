// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ddf {
    public static final void a(i13 i13Var) {
        z66 z66Var = (z66) i13Var.get(bt7.b);
        if (z66Var != null && !z66Var.isActive()) {
            throw z66Var.getCancellationException();
        }
    }

    public static final z66 b(i13 i13Var) {
        z66 z66Var = (z66) i13Var.get(bt7.b);
        if (z66Var != null) {
            return z66Var;
        }
        wd5.j(i13Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final tu3 c(z66 z66Var, boolean z, d76 d76Var) {
        return z66Var instanceof n76 ? ((n76) z66Var).z(z, d76Var) : z66Var.invokeOnCompletion(d76Var.k(), z, new c76(1, d76Var, d76.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

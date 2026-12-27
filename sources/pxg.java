// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pxg {
    public static final void a(b23 b23Var) {
        x76 x76Var = (x76) b23Var.get(vt7.b);
        if (x76Var != null && !x76Var.isActive()) {
            throw x76Var.getCancellationException();
        }
    }

    public static final x76 b(b23 b23Var) {
        x76 x76Var = (x76) b23Var.get(vt7.b);
        if (x76Var != null) {
            return x76Var;
        }
        we5.j(b23Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final tv3 c(x76 x76Var, boolean z, b86 b86Var) {
        return x76Var instanceof l86 ? ((l86) x76Var).z(z, b86Var) : x76Var.invokeOnCompletion(b86Var.k(), z, new a86(1, b86Var, b86.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

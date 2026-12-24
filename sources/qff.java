// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class qff {
    public static final void a(k23 k23Var) {
        h86 h86Var = (h86) k23Var.get(nu7.b);
        if (h86Var != null && !h86Var.isActive()) {
            throw h86Var.getCancellationException();
        }
    }

    public static final h86 b(k23 k23Var) {
        h86 h86Var = (h86) k23Var.get(nu7.b);
        if (h86Var != null) {
            return h86Var;
        }
        ff5.j(k23Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final aw3 c(h86 h86Var, boolean z, l86 l86Var) {
        return h86Var instanceof v86 ? ((v86) h86Var).z(z, l86Var) : h86Var.invokeOnCompletion(l86Var.k(), z, new k86(1, l86Var, l86.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

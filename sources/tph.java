// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class tph {
    public static final void a(hz2 hz2Var) {
        h26 h26Var = (h26) hz2Var.get(gn7.b);
        if (h26Var != null && !h26Var.isActive()) {
            throw h26Var.getCancellationException();
        }
    }

    public static final h26 b(hz2 hz2Var) {
        h26 h26Var = (h26) hz2Var.get(gn7.b);
        if (h26Var != null) {
            return h26Var;
        }
        ua5.j(hz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final ts3 c(h26 h26Var, boolean z, l26 l26Var) {
        return h26Var instanceof v26 ? ((v26) h26Var).z(z, l26Var) : h26Var.invokeOnCompletion(l26Var.k(), z, new k26(1, l26Var, l26.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

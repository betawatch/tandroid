// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class r1i {
    public static final void a(uw2 uw2Var) {
        vw5 vw5Var = (vw5) uw2Var.get(qh7.c);
        if (vw5Var != null && !vw5Var.isActive()) {
            throw vw5Var.getCancellationException();
        }
    }

    public static final vw5 b(uw2 uw2Var) {
        vw5 vw5Var = (vw5) uw2Var.get(qh7.c);
        if (vw5Var != null) {
            return vw5Var;
        }
        g65.k(uw2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final vp3 c(vw5 vw5Var, boolean z, zw5 zw5Var) {
        return vw5Var instanceof jx5 ? ((jx5) vw5Var).z(z, zw5Var) : vw5Var.invokeOnCompletion(zw5Var.k(), z, new yw5(1, zw5Var, zw5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

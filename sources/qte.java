// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class qte {
    public static final void a(sy2 sy2Var) {
        ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
        if (ax5Var != null && !ax5Var.isActive()) {
            throw ax5Var.getCancellationException();
        }
    }

    public static final ax5 b(sy2 sy2Var) {
        ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
        if (ax5Var != null) {
            return ax5Var;
        }
        no5.h(sy2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final lq3 c(ax5 ax5Var, boolean z, ex5 ex5Var) {
        return ax5Var instanceof ox5 ? ((ox5) ax5Var).z(z, ex5Var) : ax5Var.invokeOnCompletion(ex5Var.k(), z, new dx5(1, ex5Var, ex5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

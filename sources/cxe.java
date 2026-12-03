// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class cxe {
    public static final void a(jz2 jz2Var) {
        az5 az5Var = (az5) jz2Var.get(jj5.c);
        if (az5Var != null && !az5Var.isActive()) {
            throw az5Var.getCancellationException();
        }
    }

    public static final az5 b(jz2 jz2Var) {
        az5 az5Var = (az5) jz2Var.get(jj5.c);
        if (az5Var != null) {
            return az5Var;
        }
        u95.h(jz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final fr3 c(az5 az5Var, boolean z, ez5 ez5Var) {
        return az5Var instanceof oz5 ? ((oz5) az5Var).z(z, ez5Var) : az5Var.invokeOnCompletion(ez5Var.k(), z, new dz5(1, ez5Var, ez5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

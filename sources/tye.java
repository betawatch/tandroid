// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class tye {
    public static final void a(jz2 jz2Var) {
        mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
        if (mz5Var != null && !mz5Var.isActive()) {
            throw mz5Var.getCancellationException();
        }
    }

    public static final mz5 b(jz2 jz2Var) {
        mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
        if (mz5Var != null) {
            return mz5Var;
        }
        ea5.i(jz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final gr3 c(mz5 mz5Var, boolean z, qz5 qz5Var) {
        return mz5Var instanceof a06 ? ((a06) mz5Var).z(z, qz5Var) : mz5Var.invokeOnCompletion(qz5Var.k(), z, new pz5(1, qz5Var, qz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

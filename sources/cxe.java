// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class cxe {
    public static final void a(kz2 kz2Var) {
        cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
        if (cz5Var != null && !cz5Var.isActive()) {
            throw cz5Var.getCancellationException();
        }
    }

    public static final cz5 b(kz2 kz2Var) {
        cz5 cz5Var = (cz5) kz2Var.get(lj5.c);
        if (cz5Var != null) {
            return cz5Var;
        }
        w95.i(kz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final gr3 c(cz5 cz5Var, boolean z, gz5 gz5Var) {
        return cz5Var instanceof qz5 ? ((qz5) cz5Var).z(z, gz5Var) : cz5Var.invokeOnCompletion(gz5Var.k(), z, new fz5(1, gz5Var, gz5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}

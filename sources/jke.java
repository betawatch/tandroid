// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class jke {
    public static iz2 a(iz2 iz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        if (qv5.a(iz2Var.getKey(), jz2Var)) {
            return iz2Var;
        }
        return null;
    }

    public static kz2 b(iz2 iz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        return qv5.a(iz2Var.getKey(), jz2Var) ? y44.a : iz2Var;
    }

    public static kz2 c(iz2 iz2Var, kz2 kz2Var) {
        kz2Var.getClass();
        return kz2Var == y44.a ? iz2Var : (kz2) kz2Var.fold(iz2Var, new oo2((byte) 1));
    }
}

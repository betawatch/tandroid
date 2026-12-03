// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

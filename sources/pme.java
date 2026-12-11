// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class pme {
    public static oz2 a(oz2 oz2Var, pz2 pz2Var) {
        pz2Var.getClass();
        if (fx5.a(oz2Var.getKey(), pz2Var)) {
            return oz2Var;
        }
        return null;
    }

    public static qz2 b(oz2 oz2Var, pz2 pz2Var) {
        pz2Var.getClass();
        return fx5.a(oz2Var.getKey(), pz2Var) ? e54.a : oz2Var;
    }

    public static qz2 c(oz2 oz2Var, qz2 qz2Var) {
        qz2Var.getClass();
        return qz2Var == e54.a ? oz2Var : (qz2) qz2Var.fold(oz2Var, new xo2((byte) 1));
    }
}

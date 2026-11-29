// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class mle {
    public static final Object a(long j, fy2 fy2Var) {
        if (j > 0) {
            xb1 xb1Var = new xb1(1, hte.a(fy2Var));
            xb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xb1Var.e).b(j, xb1Var);
            }
            Object q = xb1Var.q();
            if (q == bz2.a) {
                return q;
            }
        }
        return icc.a;
    }

    public static final ff3 b(sy2 sy2Var) {
        qy2 qy2Var = sy2Var.get(yk2.b);
        ff3 ff3Var = qy2Var instanceof ff3 ? (ff3) qy2Var : null;
        return ff3Var == null ? jc3.a : ff3Var;
    }
}

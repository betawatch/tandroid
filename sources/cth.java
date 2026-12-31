// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class cth {
    public static final Object a(long j, hx2 hx2Var) {
        if (j > 0) {
            xb1 xb1Var = new xb1(1, c1i.a(hx2Var));
            xb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xb1Var.e).b(j, xb1Var);
            }
            Object q = xb1Var.q();
            if (q == dy2.a) {
                return q;
            }
        }
        return fgf.a;
    }

    public static final qf3 b(ux2 ux2Var) {
        sx2 sx2Var = ux2Var.get(bj5.b);
        qf3 qf3Var = sx2Var instanceof qf3 ? (qf3) sx2Var : null;
        return qf3Var == null ? cc3.a : qf3Var;
    }
}

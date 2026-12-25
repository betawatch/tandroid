// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class p5f {
    public static final Object a(long j, v13 v13Var) {
        if (j > 0) {
            xd1 xd1Var = new xd1(1, fdf.a(v13Var));
            xd1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xd1Var.e).b(j, xd1Var);
            }
            Object q = xd1Var.q();
            if (q == r23.a) {
                return q;
            }
        }
        return etc.a;
    }

    public static final ik3 b(i23 i23Var) {
        g23 g23Var = i23Var.get(xr5.a);
        ik3 ik3Var = g23Var instanceof ik3 ? (ik3) g23Var : null;
        return ik3Var == null ? tg3.a : ik3Var;
    }
}

// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class oqe {
    public static final Object a(long j, wy2 wy2Var) {
        if (j > 0) {
            wb1 wb1Var = new wb1(1, hye.a(wy2Var));
            wb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(wb1Var.e).b(j, wb1Var);
            }
            Object q = wb1Var.q();
            if (q == sz2.a) {
                return q;
            }
        }
        return vgc.a;
    }

    public static final vf3 b(jz2 jz2Var) {
        hz2 hz2Var = jz2Var.get(gl2.b);
        vf3 vf3Var = hz2Var instanceof vf3 ? (vf3) hz2Var : null;
        return vf3Var == null ? ad3.a : vf3Var;
    }
}

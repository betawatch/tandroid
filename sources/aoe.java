// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class aoe {
    public static final Object a(long j, dy2 dy2Var) {
        if (j > 0) {
            jb1 jb1Var = new jb1(1, tve.a(dy2Var));
            jb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(jb1Var.e).b(j, jb1Var);
            }
            Object q = jb1Var.q();
            if (q == zy2.a) {
                return q;
            }
        }
        return lec.a;
    }

    public static final cf3 b(qy2 qy2Var) {
        oy2 oy2Var = qy2Var.get(tk2.b);
        cf3 cf3Var = oy2Var instanceof cf3 ? (cf3) oy2Var : null;
        return cf3Var == null ? hc3.a : cf3Var;
    }
}

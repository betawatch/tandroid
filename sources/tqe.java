// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class tqe {
    public static final Object a(long j, bz2 bz2Var) {
        if (j > 0) {
            bc1 bc1Var = new bc1(1, lye.a(bz2Var));
            bc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(bc1Var.e).b(j, bc1Var);
            }
            Object q = bc1Var.q();
            if (q == xz2.a) {
                return q;
            }
        }
        return chc.a;
    }

    public static final bg3 b(oz2 oz2Var) {
        mz2 mz2Var = oz2Var.get(ll2.b);
        bg3 bg3Var = mz2Var instanceof bg3 ? (bg3) mz2Var : null;
        return bg3Var == null ? gd3.a : bg3Var;
    }
}

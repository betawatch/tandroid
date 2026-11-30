// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class tme {
    public static final Object a(long j, kx2 kx2Var) {
        if (j > 0) {
            xa1 xa1Var = new xa1(1, pue.a(kx2Var));
            xa1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xa1Var.e).b(j, xa1Var);
            }
            Object q = xa1Var.q();
            if (q == gy2.a) {
                return q;
            }
        }
        return edc.a;
    }

    public static final he3 b(xx2 xx2Var) {
        vx2 vx2Var = xx2Var.get(ak2.b);
        he3 he3Var = vx2Var instanceof he3 ? (he3) vx2Var : null;
        return he3Var == null ? nb3.a : he3Var;
    }
}

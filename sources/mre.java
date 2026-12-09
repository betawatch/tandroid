// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class mre {
    public static final Object a(long j, gz2 gz2Var) {
        if (j > 0) {
            gc1 gc1Var = new gc1(1, ize.a(gz2Var));
            gc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(gc1Var.e).b(j, gc1Var);
            }
            Object q = gc1Var.q();
            if (q == c03.a) {
                return q;
            }
        }
        return whc.a;
    }

    public static final fg3 b(tz2 tz2Var) {
        rz2 rz2Var = tz2Var.get(pl2.b);
        fg3 fg3Var = rz2Var instanceof fg3 ? (fg3) rz2Var : null;
        return fg3Var == null ? ld3.a : fg3Var;
    }
}

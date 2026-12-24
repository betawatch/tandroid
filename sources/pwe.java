// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class pwe {
    public static final Object a(long j, nz2 nz2Var) {
        if (j > 0) {
            gc1 gc1Var = new gc1(1, m4f.a(nz2Var));
            gc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(gc1Var.e).b(j, gc1Var);
            }
            Object q = gc1Var.q();
            if (q == j03.a) {
                return q;
            }
        }
        return emc.a;
    }

    public static final og3 b(a03 a03Var) {
        yz2 yz2Var = a03Var.get(bm2.b);
        og3 og3Var = yz2Var instanceof og3 ? (og3) yz2Var : null;
        return og3Var == null ? rd3.a : og3Var;
    }
}

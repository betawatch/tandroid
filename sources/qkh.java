// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class qkh {
    public static final Object a(long j, wy2 wy2Var) {
        if (j > 0) {
            mc1 mc1Var = new mc1(1, ish.a(wy2Var));
            mc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(mc1Var.e).b(j, mc1Var);
            }
            Object q = mc1Var.q();
            if (q == sz2.a) {
                return q;
            }
        }
        return a8f.a;
    }

    public static final hh3 b(jz2 jz2Var) {
        hz2 hz2Var = jz2Var.get(fm5.b);
        hh3 hh3Var = hz2Var instanceof hh3 ? (hh3) hz2Var : null;
        return hh3Var == null ? rd3.a : hh3Var;
    }
}

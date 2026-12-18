// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class g4f {
    public static final Object a(long j, v03 v03Var) {
        if (j > 0) {
            ad1 ad1Var = new ad1(1, wbf.a(v03Var));
            ad1Var.s();
            if (j < Long.MAX_VALUE) {
                b(ad1Var.e).b(j, ad1Var);
            }
            Object q = ad1Var.q();
            if (q == r13.a) {
                return q;
            }
        }
        return fsc.a;
    }

    public static final fj3 b(i13 i13Var) {
        g13 g13Var = i13Var.get(uq5.a);
        fj3 fj3Var = g13Var instanceof fj3 ? (fj3) g13Var : null;
        return fj3Var == null ? rf3.a : fj3Var;
    }
}

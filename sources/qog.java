// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class qog {
    public static final Object a(long j, o13 o13Var) {
        if (j > 0) {
            sd1 sd1Var = new sd1(1, hwg.a(o13Var));
            sd1Var.s();
            if (j < Long.MAX_VALUE) {
                b(sd1Var.e).b(j, sd1Var);
            }
            Object q = sd1Var.q();
            if (q == k23.a) {
                return q;
            }
        }
        return fce.a;
    }

    public static final ak3 b(b23 b23Var) {
        z13 z13Var = b23Var.get(qr5.a);
        ak3 ak3Var = z13Var instanceof ak3 ? (ak3) z13Var : null;
        return ak3Var == null ? mg3.a : ak3Var;
    }
}

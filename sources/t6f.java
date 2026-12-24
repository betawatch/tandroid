// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class t6f {
    public static final Object a(long j, x13 x13Var) {
        if (j > 0) {
            zd1 zd1Var = new zd1(1, jef.a(x13Var));
            zd1Var.s();
            if (j < Long.MAX_VALUE) {
                b(zd1Var.e).b(j, zd1Var);
            }
            Object q = zd1Var.q();
            if (q == t23.a) {
                return q;
            }
        }
        return nuc.a;
    }

    public static final kk3 b(k23 k23Var) {
        i23 i23Var = k23Var.get(bs5.a);
        kk3 kk3Var = i23Var instanceof kk3 ? (kk3) i23Var : null;
        return kk3Var == null ? vg3.a : kk3Var;
    }
}

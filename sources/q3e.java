// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class q3e {
    public static bg3 a(yz2 yz2Var, rv4 rv4Var) {
        bg3 bg3Var = new bg3(ume.b(yz2Var, e54.a), true);
        bg3Var.R(b03.a, bg3Var, rv4Var);
        return bg3Var;
    }

    public static yya b(yz2 yz2Var, rv4 rv4Var) {
        yya yyaVar = new yya(ume.b(yz2Var, e54.a), true);
        yyaVar.R(b03.a, yyaVar, rv4Var);
        return yyaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(qz2 qz2Var, rv4 rv4Var, dz2 dz2Var) {
        Unsafe unsafe;
        long j;
        qz2 context = dz2Var.getContext();
        qz2 plus = !((Boolean) qz2Var.fold(Boolean.FALSE, new xo2((byte) 2))).booleanValue() ? context.plus(qz2Var) : ume.a(context, qz2Var, false);
        nze.a(plus);
        if (plus == context) {
            x1a x1aVar = new x1a(dz2Var, plus);
            return ibf.a(x1aVar, x1aVar, rv4Var);
        }
        pl2 pl2Var = pl2.b;
        if (fx5.a(plus.get(pl2Var), context.get(pl2Var))) {
            dhc dhcVar = new dhc(dz2Var, plus);
            qz2 qz2Var2 = dhcVar.d;
            Object c = crd.c(qz2Var2, null);
            try {
                return ibf.a(dhcVar, dhcVar, rv4Var);
            } finally {
                crd.a(qz2Var2, c);
            }
        }
        ir3 ir3Var = new ir3(dz2Var, plus);
        try {
            vfc.c(zye.a(((yg0) rv4Var).create(ir3Var, ir3Var)), mhc.a);
            do {
                unsafe = ay.a;
                j = ir3.f;
                int intVolatile = unsafe.getIntVolatile(ir3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        xpb.d("Already suspended");
                        return null;
                    }
                    Object a = cod.a(ir3Var.v());
                    if (a instanceof xr2) {
                        throw ((xr2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(ir3Var, j, 0, 1));
            return zz2.a;
        } catch (Throwable th) {
            ir3Var.resumeWith(new ul9(th));
            throw th;
        }
    }
}

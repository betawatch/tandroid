// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class cxd {
    public static be3 a(dy2 dy2Var, ft4 ft4Var) {
        be3 be3Var = new be3(d7e.b(dy2Var, d34.a), true);
        be3Var.R(gy2.a, be3Var, ft4Var);
        return be3Var;
    }

    public static gta b(dy2 dy2Var, ft4 ft4Var) {
        gta gtaVar = new gta(d7e.b(dy2Var, d34.a), true);
        gtaVar.R(gy2.a, gtaVar, ft4Var);
        return gtaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(vx2 vx2Var, ft4 ft4Var, ix2 ix2Var) {
        Unsafe unsafe;
        long j;
        vx2 context = ix2Var.getContext();
        vx2 plus = !((Boolean) vx2Var.fold(Boolean.FALSE, new gn2((byte) 2))).booleanValue() ? context.plus(vx2Var) : d7e.a(context, vx2Var, false);
        dte.a(plus);
        if (plus == context) {
            sw9 sw9Var = new sw9(ix2Var, plus);
            return x4f.a(sw9Var, sw9Var, ft4Var);
        }
        zj2 zj2Var = zj2.b;
        if (us5.a(plus.get(zj2Var), context.get(zj2Var))) {
            pbc pbcVar = new pbc(ix2Var, plus);
            vx2 vx2Var2 = pbcVar.d;
            Object c = ukd.c(vx2Var2, null);
            try {
                return x4f.a(pbcVar, pbcVar, ft4Var);
            } finally {
                ukd.a(vx2Var2, c);
            }
        }
        jp3 jp3Var = new jp3(ix2Var, plus);
        try {
            iac.c(use.a(((qf0) ft4Var).create(jp3Var, jp3Var)), xbc.a);
            do {
                unsafe = ex.a;
                j = jp3.f;
                int intVolatile = unsafe.getIntVolatile(jp3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        wtb.i("Already suspended");
                        return null;
                    }
                    Object a = vhd.a(jp3Var.v());
                    if (a instanceof hq2) {
                        throw ((hq2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(jp3Var, j, 0, 1));
            return ey2.a;
        } catch (Throwable th) {
            jp3Var.resumeWith(new qg9(th));
            throw th;
        }
    }
}

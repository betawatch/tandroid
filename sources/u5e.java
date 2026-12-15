// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class u5e {
    public static og3 a(l03 l03Var, hw4 hw4Var) {
        og3 og3Var = new og3(fpe.b(l03Var, v54.a), true);
        og3Var.R(o03.a, og3Var, hw4Var);
        return og3Var;
    }

    public static m0b b(l03 l03Var, hw4 hw4Var) {
        m0b m0bVar = new m0b(fpe.b(l03Var, v54.a), true);
        m0bVar.R(o03.a, m0bVar, hw4Var);
        return m0bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(d03 d03Var, hw4 hw4Var, qz2 qz2Var) {
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        d03 plus = !((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue() ? context.plus(d03Var) : fpe.a(context, d03Var, false);
        u1f.a(plus);
        if (plus == context) {
            h3a h3aVar = new h3a(qz2Var, plus);
            return ndf.a(h3aVar, h3aVar, hw4Var);
        }
        bm2 bm2Var = bm2.b;
        if (ey5.a(plus.get(bm2Var), context.get(bm2Var))) {
            fjc fjcVar = new fjc(qz2Var, plus);
            d03 d03Var2 = fjcVar.d;
            Object c = gtd.c(d03Var2, null);
            try {
                return ndf.a(fjcVar, fjcVar, hw4Var);
            } finally {
                gtd.a(d03Var2, c);
            }
        }
        zr3 zr3Var = new zr3(qz2Var, plus);
        try {
            xhc.c(f1f.a(((yg0) hw4Var).create(zr3Var, zr3Var)), ojc.a);
            do {
                unsafe = cy.a;
                j = zr3.f;
                int intVolatile = unsafe.getIntVolatile(zr3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        trb.b("Already suspended");
                        return null;
                    }
                    Object a = gqd.a(zr3Var.v());
                    if (a instanceof js2) {
                        throw ((js2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(zr3Var, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            zr3Var.resumeWith(new bn9(th));
            throw th;
        }
    }
}

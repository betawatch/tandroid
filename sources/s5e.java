// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class s5e {
    public static og3 a(l03 l03Var, gw4 gw4Var) {
        og3 og3Var = new og3(dpe.b(l03Var, u54.a), true);
        og3Var.R(o03.a, og3Var, gw4Var);
        return og3Var;
    }

    public static l0b b(l03 l03Var, gw4 gw4Var) {
        l0b l0bVar = new l0b(dpe.b(l03Var, u54.a), true);
        l0bVar.R(o03.a, l0bVar, gw4Var);
        return l0bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(d03 d03Var, gw4 gw4Var, qz2 qz2Var) {
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        d03 plus = !((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue() ? context.plus(d03Var) : dpe.a(context, d03Var, false);
        s1f.a(plus);
        if (plus == context) {
            g3a g3aVar = new g3a(qz2Var, plus);
            return ldf.a(g3aVar, g3aVar, gw4Var);
        }
        bm2 bm2Var = bm2.b;
        if (dy5.a(plus.get(bm2Var), context.get(bm2Var))) {
            djc djcVar = new djc(qz2Var, plus);
            d03 d03Var2 = djcVar.d;
            Object c = etd.c(d03Var2, null);
            try {
                return ldf.a(djcVar, djcVar, gw4Var);
            } finally {
                etd.a(d03Var2, c);
            }
        }
        yr3 yr3Var = new yr3(qz2Var, plus);
        try {
            vhc.c(d1f.a(((yg0) gw4Var).create(yr3Var, yr3Var)), mjc.a);
            do {
                unsafe = cy.a;
                j = yr3.f;
                int intVolatile = unsafe.getIntVolatile(yr3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        prb.b("Already suspended");
                        return null;
                    }
                    Object a = eqd.a(yr3Var.v());
                    if (a instanceof js2) {
                        throw ((js2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(yr3Var, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            yr3Var.resumeWith(new an9(th));
            throw th;
        }
    }
}

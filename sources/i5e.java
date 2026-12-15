// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class i5e {
    public static og3 a(l03 l03Var, ew4 ew4Var) {
        og3 og3Var = new og3(toe.b(l03Var, s54.a), true);
        og3Var.R(o03.a, og3Var, ew4Var);
        return og3Var;
    }

    public static i0b b(l03 l03Var, ew4 ew4Var) {
        i0b i0bVar = new i0b(toe.b(l03Var, s54.a), true);
        i0bVar.R(o03.a, i0bVar, ew4Var);
        return i0bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(d03 d03Var, ew4 ew4Var, qz2 qz2Var) {
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        d03 plus = !((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue() ? context.plus(d03Var) : toe.a(context, d03Var, false);
        i1f.a(plus);
        if (plus == context) {
            d3a d3aVar = new d3a(qz2Var, plus);
            return bdf.a(d3aVar, d3aVar, ew4Var);
        }
        bm2 bm2Var = bm2.b;
        if (by5.a(plus.get(bm2Var), context.get(bm2Var))) {
            wic wicVar = new wic(qz2Var, plus);
            d03 d03Var2 = wicVar.d;
            Object c = usd.c(d03Var2, null);
            try {
                return bdf.a(wicVar, wicVar, ew4Var);
            } finally {
                usd.a(d03Var2, c);
            }
        }
        wr3 wr3Var = new wr3(qz2Var, plus);
        try {
            ohc.c(t0f.a(((yg0) ew4Var).create(wr3Var, wr3Var)), fjc.a);
            do {
                unsafe = cy.a;
                j = wr3.f;
                int intVolatile = unsafe.getIntVolatile(wr3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        irb.b("Already suspended");
                        return null;
                    }
                    Object a = upd.a(wr3Var.v());
                    if (a instanceof js2) {
                        throw ((js2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(wr3Var, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            wr3Var.resumeWith(new xm9(th));
            throw th;
        }
    }
}

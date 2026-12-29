// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class uwg {
    public static eh3 a(rz2 rz2Var, lx4 lx4Var) {
        eh3 eh3Var = new eh3(qhh.b(rz2Var, a64.a), true);
        eh3Var.R(uz2.a, eh3Var, lx4Var);
        return eh3Var;
    }

    public static p0b b(rz2 rz2Var, lx4 lx4Var) {
        p0b p0bVar = new p0b(qhh.b(rz2Var, a64.a), true);
        p0bVar.R(uz2.a, p0bVar, lx4Var);
        return p0bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(jz2 jz2Var, lx4 lx4Var, wy2 wy2Var) {
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        jz2 plus = !((Boolean) jz2Var.fold(Boolean.FALSE, new uo2((byte) 2))).booleanValue() ? context.plus(jz2Var) : qhh.a(context, jz2Var, false);
        mth.a(plus);
        if (plus == context) {
            i4a i4aVar = new i4a(wy2Var, plus);
            return x4i.a(i4aVar, i4aVar, lx4Var);
        }
        fm5 fm5Var = fm5.b;
        if (vy5.a(plus.get(fm5Var), context.get(fm5Var))) {
            r7f r7fVar = new r7f(wy2Var, plus);
            jz2 jz2Var2 = r7fVar.d;
            Object c = ojg.c(jz2Var2, null);
            try {
                return x4i.a(r7fVar, r7fVar, lx4Var);
            } finally {
                ojg.a(jz2Var2, c);
            }
        }
        ps3 ps3Var = new ps3(wy2Var, plus);
        try {
            k6f.c(ish.a(((oh0) lx4Var).create(ps3Var, ps3Var)), a8f.a);
            do {
                unsafe = ny.a;
                j = ps3.f;
                int intVolatile = unsafe.getIntVolatile(ps3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        rfe.b("Already suspended");
                        return null;
                    }
                    Object a = ogg.a(ps3Var.v());
                    if (a instanceof vr2) {
                        throw ((vr2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(ps3Var, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            ps3Var.resumeWith(new bo9(th));
            throw th;
        }
    }
}

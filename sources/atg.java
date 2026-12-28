// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class atg {
    public static dh3 a(pz2 pz2Var, kx4 kx4Var) {
        dh3 dh3Var = new dh3(xdh.b(pz2Var, z54.a), true);
        dh3Var.R(sz2.a, dh3Var, kx4Var);
        return dh3Var;
    }

    public static uya b(pz2 pz2Var, kx4 kx4Var) {
        uya uyaVar = new uya(xdh.b(pz2Var, z54.a), true);
        uyaVar.R(sz2.a, uyaVar, kx4Var);
        return uyaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(hz2 hz2Var, kx4 kx4Var, uy2 uy2Var) {
        Unsafe unsafe;
        long j;
        hz2 context = uy2Var.getContext();
        hz2 plus = !((Boolean) hz2Var.fold(Boolean.FALSE, new to2((byte) 2))).booleanValue() ? context.plus(hz2Var) : xdh.a(context, hz2Var, false);
        tph.a(plus);
        if (plus == context) {
            n2a n2aVar = new n2a(uy2Var, plus);
            return g1i.a(n2aVar, n2aVar, kx4Var);
        }
        dm5 dm5Var = dm5.b;
        if (uy5.a(plus.get(dm5Var), context.get(dm5Var))) {
            a4f a4fVar = new a4f(uy2Var, plus);
            hz2 hz2Var2 = a4fVar.d;
            Object c = wfg.c(hz2Var2, null);
            try {
                return g1i.a(a4fVar, a4fVar, kx4Var);
            } finally {
                wfg.a(hz2Var2, c);
            }
        }
        os3 os3Var = new os3(uy2Var, plus);
        try {
            l1g.a(dph.a(((oh0) kx4Var).create(os3Var, os3Var)), j4f.a);
            do {
                unsafe = ny.a;
                j = os3.f;
                int intVolatile = unsafe.getIntVolatile(os3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        vce.b("Already suspended");
                        return null;
                    }
                    Object a = ycg.a(os3Var.v());
                    if (a instanceof ur2) {
                        throw ((ur2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(os3Var, j, 0, 1));
            return qz2.a;
        } catch (Throwable th) {
            os3Var.resumeWith(new im9(th));
            throw th;
        }
    }
}

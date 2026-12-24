// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class bje {
    public static hk3 a(s23 s23Var, q15 q15Var) {
        hk3 hk3Var = new hk3(z2f.b(s23Var, v94.a), true);
        hk3Var.R(v23.a, hk3Var, q15Var);
        return hk3Var;
    }

    public static dab b(s23 s23Var, q15 q15Var) {
        dab dabVar = new dab(z2f.b(s23Var, v94.a), true);
        dabVar.R(v23.a, dabVar, q15Var);
        return dabVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(k23 k23Var, q15 q15Var, x13 x13Var) {
        Unsafe unsafe;
        long j;
        k23 context = x13Var.getContext();
        k23 plus = !((Boolean) k23Var.fold(Boolean.FALSE, new qr2((byte) 2))).booleanValue() ? context.plus(k23Var) : z2f.a(context, k23Var, false);
        qff.a(plus);
        if (plus == context) {
            nca ncaVar = new nca(x13Var, plus);
            return vqf.a(ncaVar, ncaVar, q15Var);
        }
        bs5 bs5Var = bs5.a;
        if (q46.a(plus.get(bs5Var), context.get(bs5Var))) {
            euc eucVar = new euc(x13Var, plus);
            k23 k23Var2 = eucVar.d;
            Object c = g6e.c(k23Var2, null);
            try {
                return vqf.a(eucVar, eucVar, q15Var);
            } finally {
                g6e.a(k23Var2, c);
            }
        }
        vv3 vv3Var = new vv3(x13Var, plus);
        try {
            we8.b(jef.a(((ki0) q15Var).create(vv3Var, vv3Var)), nuc.a);
            do {
                unsafe = ez.a;
                j = vv3.f;
                int intVolatile = unsafe.getIntVolatile(vv3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        w5c.h("Already suspended");
                        return null;
                    }
                    Object a = e3e.a(vv3Var.v());
                    if (a instanceof ru2) {
                        throw ((ru2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(vv3Var, j, 0, 1));
            return t23.a;
        } catch (Throwable th) {
            vv3Var.resumeWith(new tv9(th));
            throw th;
        }
    }
}

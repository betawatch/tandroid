// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class k0e {
    public static ze3 a(yy2 yy2Var, gu4 gu4Var) {
        ze3 ze3Var = new ze3(qje.b(yy2Var, c44.a), true);
        ze3Var.R(bz2.a, ze3Var, gu4Var);
        return ze3Var;
    }

    public static tva b(yy2 yy2Var, gu4 gu4Var) {
        tva tvaVar = new tva(qje.b(yy2Var, c44.a), true);
        tvaVar.R(bz2.a, tvaVar, gu4Var);
        return tvaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(qy2 qy2Var, gu4 gu4Var, dy2 dy2Var) {
        Unsafe unsafe;
        long j;
        qy2 context = dy2Var.getContext();
        qy2 plus = !((Boolean) qy2Var.fold(Boolean.FALSE, new ao2((byte) 2))).booleanValue() ? context.plus(qy2Var) : qje.a(context, qy2Var, false);
        fwe.a(plus);
        if (plus == context) {
            dz9 dz9Var = new dz9(dy2Var, plus);
            return w7f.a(dz9Var, dz9Var, gu4Var);
        }
        tk2 tk2Var = tk2.b;
        if (uu5.a(plus.get(tk2Var), context.get(tk2Var))) {
            dec decVar = new dec(dy2Var, plus);
            qy2 qy2Var2 = decVar.d;
            Object c = xnd.c(qy2Var2, null);
            try {
                return w7f.a(decVar, decVar, gu4Var);
            } finally {
                xnd.a(qy2Var2, c);
            }
        }
        fq3 fq3Var = new fq3(dy2Var, plus);
        try {
            wcc.c(tve.a(((ag0) gu4Var).create(fq3Var, fq3Var)), lec.a);
            do {
                unsafe = dx.a;
                j = fq3.f;
                int intVolatile = unsafe.getIntVolatile(fq3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        rmb.g("Already suspended");
                        return null;
                    }
                    Object a = wkd.a(fq3Var.v());
                    if (a instanceof br2) {
                        throw ((br2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(fq3Var, j, 0, 1));
            return zy2.a;
        } catch (Throwable th) {
            fq3Var.resumeWith(new bj9(th));
            throw th;
        }
    }
}

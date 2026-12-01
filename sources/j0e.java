// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class j0e {
    public static ze3 a(yy2 yy2Var, hu4 hu4Var) {
        ze3 ze3Var = new ze3(pje.b(yy2Var, d44.a), true);
        ze3Var.R(bz2.a, ze3Var, hu4Var);
        return ze3Var;
    }

    public static sva b(yy2 yy2Var, hu4 hu4Var) {
        sva svaVar = new sva(pje.b(yy2Var, d44.a), true);
        svaVar.R(bz2.a, svaVar, hu4Var);
        return svaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(qy2 qy2Var, hu4 hu4Var, dy2 dy2Var) {
        Unsafe unsafe;
        long j;
        qy2 context = dy2Var.getContext();
        qy2 plus = !((Boolean) qy2Var.fold(Boolean.FALSE, new ao2((byte) 2))).booleanValue() ? context.plus(qy2Var) : pje.a(context, qy2Var, false);
        ewe.a(plus);
        if (plus == context) {
            cz9 cz9Var = new cz9(dy2Var, plus);
            return v7f.a(cz9Var, cz9Var, hu4Var);
        }
        tk2 tk2Var = tk2.b;
        if (vu5.a(plus.get(tk2Var), context.get(tk2Var))) {
            bec becVar = new bec(dy2Var, plus);
            qy2 qy2Var2 = becVar.d;
            Object c = wnd.c(qy2Var2, null);
            try {
                return v7f.a(becVar, becVar, hu4Var);
            } finally {
                wnd.a(qy2Var2, c);
            }
        }
        gq3 gq3Var = new gq3(dy2Var, plus);
        try {
            ucc.c(sve.a(((ag0) hu4Var).create(gq3Var, gq3Var)), jec.a);
            do {
                unsafe = dx.a;
                j = gq3.f;
                int intVolatile = unsafe.getIntVolatile(gq3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        qmb.g("Already suspended");
                        return null;
                    }
                    Object a = vkd.a(gq3Var.v());
                    if (a instanceof br2) {
                        throw ((br2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(gq3Var, j, 0, 1));
            return zy2.a;
        } catch (Throwable th) {
            gq3Var.resumeWith(new bj9(th));
            throw th;
        }
    }
}

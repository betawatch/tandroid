// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class i2g {
    public static yj3 a(k23 k23Var, k15 k15Var) {
        yj3 yj3Var = new yj3(lmg.b(k23Var, p94.a), true);
        yj3Var.R(n23.a, yj3Var, k15Var);
        return yj3Var;
    }

    public static w9b b(k23 k23Var, k15 k15Var) {
        w9b w9bVar = new w9b(lmg.b(k23Var, p94.a), true);
        w9bVar.R(n23.a, w9bVar, k15Var);
        return w9bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(c23 c23Var, k15 k15Var, p13 p13Var) {
        Unsafe unsafe;
        long j;
        c23 context = p13Var.getContext();
        c23 plus = !((Boolean) c23Var.fold(Boolean.FALSE, new ir2((byte) 2))).booleanValue() ? context.plus(c23Var) : lmg.a(context, c23Var, false);
        xyg.a(plus);
        if (plus == context) {
            fca fcaVar = new fca(p13Var, plus);
            return iah.a(fcaVar, fcaVar, k15Var);
        }
        sr5 sr5Var = sr5.a;
        if (i46.a(plus.get(sr5Var), context.get(sr5Var))) {
            ide ideVar = new ide(p13Var, plus);
            c23 c23Var2 = ideVar.d;
            Object c = opf.c(c23Var2, null);
            try {
                return iah.a(ideVar, ideVar, k15Var);
            } finally {
                opf.a(c23Var2, c);
            }
        }
        pv3 pv3Var = new pv3(p13Var, plus);
        try {
            ace.c(uxg.a(((hi0) k15Var).create(pv3Var, pv3Var)), rde.a);
            do {
                unsafe = cz.a;
                j = pv3.f;
                int intVolatile = unsafe.getIntVolatile(pv3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        dld.b("Already suspended");
                        return null;
                    }
                    Object a = mmf.a(pv3Var.v());
                    if (a instanceof ju2) {
                        throw ((ju2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(pv3Var, j, 0, 1));
            return l23.a;
        } catch (Throwable th) {
            pv3Var.resumeWith(new ov9(th));
            throw th;
        }
    }
}

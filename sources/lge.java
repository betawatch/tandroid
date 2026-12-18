// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class lge {
    public static cj3 a(q13 q13Var, l05 l05Var) {
        cj3 cj3Var = new cj3(l0f.b(q13Var, o84.a), true);
        cj3Var.R(t13.a, cj3Var, l05Var);
        return cj3Var;
    }

    public static h8b b(q13 q13Var, l05 l05Var) {
        h8b h8bVar = new h8b(l0f.b(q13Var, o84.a), true);
        h8bVar.R(t13.a, h8bVar, l05Var);
        return h8bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(i13 i13Var, l05 l05Var, v03 v03Var) {
        Unsafe unsafe;
        long j;
        i13 context = v03Var.getContext();
        i13 plus = !((Boolean) i13Var.fold(Boolean.FALSE, new nq2((byte) 2))).booleanValue() ? context.plus(i13Var) : l0f.a(context, i13Var, false);
        ddf.a(plus);
        if (plus == context) {
            zaa zaaVar = new zaa(v03Var, plus);
            return iof.a(zaaVar, zaaVar, l05Var);
        }
        uq5 uq5Var = uq5.a;
        if (j36.a(plus.get(uq5Var), context.get(uq5Var))) {
            wrc wrcVar = new wrc(v03Var, plus);
            i13 i13Var2 = wrcVar.d;
            Object c = r3e.c(i13Var2, null);
            try {
                return iof.a(wrcVar, wrcVar, l05Var);
            } finally {
                r3e.a(i13Var2, c);
            }
        }
        ou3 ou3Var = new ou3(v03Var, plus);
        try {
            hd8.b(wbf.a(((jh0) l05Var).create(ou3Var, ou3Var)), fsc.a);
            do {
                unsafe = ey.a;
                j = ou3.f;
                int intVolatile = unsafe.getIntVolatile(ou3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        wzb.b("Already suspended");
                        return null;
                    }
                    Object a = q0e.a(ou3Var.v());
                    if (a instanceof ot2) {
                        throw ((ot2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(ou3Var, j, 0, 1));
            return r13.a;
        } catch (Throwable th) {
            ou3Var.resumeWith(new cu9(th));
            throw th;
        }
    }
}

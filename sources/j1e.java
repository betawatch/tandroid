// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class j1e {
    public static sf3 a(rz2 rz2Var, zu4 zu4Var) {
        sf3 sf3Var = new sf3(oke.b(rz2Var, x44.a), true);
        sf3Var.R(uz2.a, sf3Var, zu4Var);
        return sf3Var;
    }

    public static lwa b(rz2 rz2Var, zu4 zu4Var) {
        lwa lwaVar = new lwa(oke.b(rz2Var, x44.a), true);
        lwaVar.R(uz2.a, lwaVar, zu4Var);
        return lwaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(jz2 jz2Var, zu4 zu4Var, wy2 wy2Var) {
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        jz2 plus = !((Boolean) jz2Var.fold(Boolean.FALSE, new no2((byte) 2))).booleanValue() ? context.plus(jz2Var) : oke.a(context, jz2Var, false);
        cxe.a(plus);
        if (plus == context) {
            sz9 sz9Var = new sz9(wy2Var, plus);
            return v8f.a(sz9Var, sz9Var, zu4Var);
        }
        gl2 gl2Var = gl2.b;
        if (ov5.a(plus.get(gl2Var), context.get(gl2Var))) {
            xec xecVar = new xec(wy2Var, plus);
            jz2 jz2Var2 = xecVar.d;
            Object c = wod.c(jz2Var2, null);
            try {
                return v8f.a(xecVar, xecVar, zu4Var);
            } finally {
                wod.a(jz2Var2, c);
            }
        }
        ar3 ar3Var = new ar3(wy2Var, plus);
        try {
            qdc.c(qwe.a(((ng0) zu4Var).create(ar3Var, ar3Var)), ffc.a);
            do {
                unsafe = qx.a;
                j = ar3.f;
                int intVolatile = unsafe.getIntVolatile(ar3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        jnb.g("Already suspended");
                        return null;
                    }
                    Object a = vld.a(ar3Var.v());
                    if (a instanceof or2) {
                        throw ((or2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(ar3Var, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            ar3Var.resumeWith(new qj9(th));
            throw th;
        }
    }
}

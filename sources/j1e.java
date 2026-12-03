// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class j1e {
    public static tf3 a(sz2 sz2Var, bv4 bv4Var) {
        tf3 tf3Var = new tf3(oke.b(sz2Var, y44.a), true);
        tf3Var.R(vz2.a, tf3Var, bv4Var);
        return tf3Var;
    }

    public static mwa b(sz2 sz2Var, bv4 bv4Var) {
        mwa mwaVar = new mwa(oke.b(sz2Var, y44.a), true);
        mwaVar.R(vz2.a, mwaVar, bv4Var);
        return mwaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(kz2 kz2Var, bv4 bv4Var, xy2 xy2Var) {
        Unsafe unsafe;
        long j;
        kz2 context = xy2Var.getContext();
        kz2 plus = !((Boolean) kz2Var.fold(Boolean.FALSE, new oo2((byte) 2))).booleanValue() ? context.plus(kz2Var) : oke.a(context, kz2Var, false);
        cxe.a(plus);
        if (plus == context) {
            tz9 tz9Var = new tz9(xy2Var, plus);
            return v8f.a(tz9Var, tz9Var, bv4Var);
        }
        hl2 hl2Var = hl2.b;
        if (qv5.a(plus.get(hl2Var), context.get(hl2Var))) {
            yec yecVar = new yec(xy2Var, plus);
            kz2 kz2Var2 = yecVar.d;
            Object c = wod.c(kz2Var2, null);
            try {
                return v8f.a(yecVar, yecVar, bv4Var);
            } finally {
                wod.a(kz2Var2, c);
            }
        }
        br3 br3Var = new br3(xy2Var, plus);
        try {
            rdc.c(qwe.a(((og0) bv4Var).create(br3Var, br3Var)), gfc.a);
            do {
                unsafe = rx.a;
                j = br3.f;
                int intVolatile = unsafe.getIntVolatile(br3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        knb.g("Already suspended");
                        return null;
                    }
                    Object a = vld.a(br3Var.v());
                    if (a instanceof pr2) {
                        throw ((pr2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(br3Var, j, 0, 1));
            return tz2.a;
        } catch (Throwable th) {
            br3Var.resumeWith(new rj9(th));
            throw th;
        }
    }
}

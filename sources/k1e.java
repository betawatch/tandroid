// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class k1e {
    public static sf3 a(rz2 rz2Var, av4 av4Var) {
        sf3 sf3Var = new sf3(pke.b(rz2Var, x44.a), true);
        sf3Var.R(uz2.a, sf3Var, av4Var);
        return sf3Var;
    }

    public static mwa b(rz2 rz2Var, av4 av4Var) {
        mwa mwaVar = new mwa(pke.b(rz2Var, x44.a), true);
        mwaVar.R(uz2.a, mwaVar, av4Var);
        return mwaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(jz2 jz2Var, av4 av4Var, wy2 wy2Var) {
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        jz2 plus = !((Boolean) jz2Var.fold(Boolean.FALSE, new no2((byte) 2))).booleanValue() ? context.plus(jz2Var) : pke.a(context, jz2Var, false);
        dxe.a(plus);
        if (plus == context) {
            tz9 tz9Var = new tz9(wy2Var, plus);
            return w8f.a(tz9Var, tz9Var, av4Var);
        }
        gl2 gl2Var = gl2.b;
        if (pv5.a(plus.get(gl2Var), context.get(gl2Var))) {
            yec yecVar = new yec(wy2Var, plus);
            jz2 jz2Var2 = yecVar.d;
            Object c = xod.c(jz2Var2, null);
            try {
                return w8f.a(yecVar, yecVar, av4Var);
            } finally {
                xod.a(jz2Var2, c);
            }
        }
        ar3 ar3Var = new ar3(wy2Var, plus);
        try {
            rdc.c(rwe.a(((ng0) av4Var).create(ar3Var, ar3Var)), gfc.a);
            do {
                unsafe = qx.a;
                j = ar3.f;
                int intVolatile = unsafe.getIntVolatile(ar3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        knb.g("Already suspended");
                        return null;
                    }
                    Object a = wld.a(ar3Var.v());
                    if (a instanceof or2) {
                        throw ((or2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(ar3Var, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            ar3Var.resumeWith(new rj9(th));
            throw th;
        }
    }
}

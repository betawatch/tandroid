// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ige {
    public static Object a(l05 l05Var) {
        Thread currentThread = Thread.currentThread();
        uq5 uq5Var = uq5.a;
        ua4 a = t9c.a();
        i13 a2 = l0f.a(o84.a, a, true);
        ih3 ih3Var = qu3.a;
        if (a2 != ih3Var && a2.get(uq5Var) == null) {
            a2 = a2.plus(ih3Var);
        }
        pm0 pm0Var = new pm0(a2, currentThread, a);
        pm0Var.R(t13.a, pm0Var, l05Var);
        ua4 ua4Var = pm0Var.f;
        if (ua4Var != null) {
            int i = ua4.f;
            ua4Var.i(false);
        }
        while (!Thread.interrupted()) {
            try {
                long k = ua4Var != null ? ua4Var.k() : Long.MAX_VALUE;
                if (!(pm0Var.v() instanceof o06)) {
                    Object a3 = q0e.a(pm0Var.v());
                    ot2 ot2Var = a3 instanceof ot2 ? (ot2) a3 : null;
                    if (ot2Var == null) {
                        return a3;
                    }
                    throw ot2Var.a;
                }
                LockSupport.parkNanos(pm0Var, k);
            } finally {
                if (ua4Var != null) {
                    int i2 = ua4.f;
                    ua4Var.h(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pm0Var.i(interruptedException);
        throw interruptedException;
    }
}

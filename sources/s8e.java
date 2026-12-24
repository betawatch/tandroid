// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class s8e {
    public static Object a(ow4 ow4Var) {
        Thread currentThread = Thread.currentThread();
        bm2 bm2Var = bm2.b;
        v74 a = y3c.a();
        a03 a2 = ese.a(t54.a, a, true);
        if3 if3Var = es3.a;
        if (a2 != if3Var && a2.get(bm2Var) == null) {
            a2 = a2.plus(if3Var);
        }
        yl0 yl0Var = new yl0(a2, currentThread, a);
        yl0Var.R(l03.a, yl0Var, ow4Var);
        v74 v74Var = yl0Var.f;
        if (v74Var != null) {
            int i = v74.f;
            v74Var.h(false);
        }
        while (!Thread.interrupted()) {
            try {
                long i2 = v74Var != null ? v74Var.i() : Long.MAX_VALUE;
                if (!(yl0Var.v() instanceof dw5)) {
                    Object a3 = ltd.a(yl0Var.v());
                    hs2 hs2Var = a3 instanceof hs2 ? (hs2) a3 : null;
                    if (hs2Var == null) {
                        return a3;
                    }
                    throw hs2Var.a;
                }
                LockSupport.parkNanos(yl0Var, i2);
            } finally {
                if (v74Var != null) {
                    int i3 = v74.f;
                    v74Var.g(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        yl0Var.i(interruptedException);
        throw interruptedException;
    }
}

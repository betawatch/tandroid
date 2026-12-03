// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class e1e {
    public static Object a(bv4 bv4Var) {
        Thread currentThread = Thread.currentThread();
        hl2 hl2Var = hl2.b;
        b74 a = zwb.a();
        kz2 a2 = oke.a(y44.a, a, true);
        qe3 qe3Var = dr3.a;
        if (a2 != qe3Var && a2.get(hl2Var) == null) {
            a2 = a2.plus(qe3Var);
        }
        nl0 nl0Var = new nl0(a2, currentThread, a);
        nl0Var.R(vz2.a, nl0Var, bv4Var);
        b74 b74Var = nl0Var.f;
        if (b74Var != null) {
            int i = b74.f;
            b74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = b74Var != null ? b74Var.h() : Long.MAX_VALUE;
                if (!(nl0Var.v() instanceof ct5)) {
                    Object a3 = vld.a(nl0Var.v());
                    pr2 pr2Var = a3 instanceof pr2 ? (pr2) a3 : null;
                    if (pr2Var == null) {
                        return a3;
                    }
                    throw pr2Var.a;
                }
                LockSupport.parkNanos(nl0Var, h);
            } finally {
                if (b74Var != null) {
                    int i2 = b74.f;
                    b74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        nl0Var.i(interruptedException);
        throw interruptedException;
    }
}

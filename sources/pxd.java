// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pxd {
    public static Object a(kt4 kt4Var) {
        Thread currentThread = Thread.currentThread();
        yk2 yk2Var = yk2.b;
        d64 a = fub.a();
        sy2 a2 = wge.a(z34.a, a, true);
        yd3 yd3Var = iq3.a;
        if (a2 != yd3Var && a2.get(yk2Var) == null) {
            a2 = a2.plus(yd3Var);
        }
        pl0 pl0Var = new pl0(a2, currentThread, a);
        pl0Var.R(dz2.a, pl0Var, kt4Var);
        d64 d64Var = pl0Var.f;
        if (d64Var != null) {
            int i = d64.f;
            d64Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = d64Var != null ? d64Var.h() : Long.MAX_VALUE;
                if (!(pl0Var.v() instanceof cr5)) {
                    Object a3 = mid.a(pl0Var.v());
                    er2 er2Var = a3 instanceof er2 ? (er2) a3 : null;
                    if (er2Var == null) {
                        return a3;
                    }
                    throw er2Var.a;
                }
                LockSupport.parkNanos(pl0Var, h);
            } finally {
                if (d64Var != null) {
                    int i2 = d64.f;
                    d64Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pl0Var.i(interruptedException);
        throw interruptedException;
    }
}

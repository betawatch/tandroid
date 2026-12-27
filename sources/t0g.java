// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class t0g {
    public static Object a(j15 j15Var) {
        Thread currentThread = Thread.currentThread();
        qr5 qr5Var = qr5.a;
        tb4 a = ptd.a();
        b23 a2 = hlg.a(o94.a, a, true);
        ci3 ci3Var = qv3.a;
        if (a2 != ci3Var && a2.get(qr5Var) == null) {
            a2 = a2.plus(ci3Var);
        }
        mn0 mn0Var = new mn0(a2, currentThread, a);
        mn0Var.R(m23.a, mn0Var, j15Var);
        tb4 tb4Var = mn0Var.f;
        if (tb4Var != null) {
            int i = tb4.f;
            tb4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                long l = tb4Var != null ? tb4Var.l() : Long.MAX_VALUE;
                if (!(mn0Var.v() instanceof l16)) {
                    Object a3 = blf.a(mn0Var.v());
                    iu2 iu2Var = a3 instanceof iu2 ? (iu2) a3 : null;
                    if (iu2Var == null) {
                        return a3;
                    }
                    throw iu2Var.a;
                }
                LockSupport.parkNanos(mn0Var, l);
            } finally {
                if (tb4Var != null) {
                    int i2 = tb4.f;
                    tb4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        mn0Var.i(interruptedException);
        throw interruptedException;
    }
}

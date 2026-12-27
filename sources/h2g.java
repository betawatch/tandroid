// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class h2g {
    public static Object a(k15 k15Var) {
        Thread currentThread = Thread.currentThread();
        sr5 sr5Var = sr5.a;
        ub4 a = zud.a();
        c23 a2 = lmg.a(p94.a, a, true);
        di3 di3Var = rv3.a;
        if (a2 != di3Var && a2.get(sr5Var) == null) {
            a2 = a2.plus(di3Var);
        }
        mn0 mn0Var = new mn0(a2, currentThread, a);
        mn0Var.R(n23.a, mn0Var, k15Var);
        ub4 ub4Var = mn0Var.f;
        if (ub4Var != null) {
            int i = ub4.f;
            ub4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                long l = ub4Var != null ? ub4Var.l() : Long.MAX_VALUE;
                if (!(mn0Var.v() instanceof n16)) {
                    Object a3 = mmf.a(mn0Var.v());
                    ju2 ju2Var = a3 instanceof ju2 ? (ju2) a3 : null;
                    if (ju2Var == null) {
                        return a3;
                    }
                    throw ju2Var.a;
                }
                LockSupport.parkNanos(mn0Var, l);
            } finally {
                if (ub4Var != null) {
                    int i2 = ub4.f;
                    ub4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        mn0Var.i(interruptedException);
        throw interruptedException;
    }
}

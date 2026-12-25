// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class she {
    public static Object a(o15 o15Var) {
        Thread currentThread = Thread.currentThread();
        xr5 xr5Var = xr5.a;
        zb4 a = mac.a();
        i23 a2 = w1f.a(t94.a, a, true);
        ki3 ki3Var = vv3.a;
        if (a2 != ki3Var && a2.get(xr5Var) == null) {
            a2 = a2.plus(ki3Var);
        }
        pn0 pn0Var = new pn0(a2, currentThread, a);
        pn0Var.R(t23.a, pn0Var, o15Var);
        zb4 zb4Var = pn0Var.f;
        if (zb4Var != null) {
            int i = zb4.f;
            zb4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                long l = zb4Var != null ? zb4Var.l() : Long.MAX_VALUE;
                if (!(pn0Var.v() instanceof r16)) {
                    Object a3 = w1e.a(pn0Var.v());
                    pu2 pu2Var = a3 instanceof pu2 ? (pu2) a3 : null;
                    if (pu2Var == null) {
                        return a3;
                    }
                    throw pu2Var.a;
                }
                LockSupport.parkNanos(pn0Var, l);
            } finally {
                if (zb4Var != null) {
                    int i2 = zb4.f;
                    zb4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pn0Var.i(interruptedException);
        throw interruptedException;
    }
}

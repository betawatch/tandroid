// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class l3e {
    public static Object a(rv4 rv4Var) {
        Thread currentThread = Thread.currentThread();
        pl2 pl2Var = pl2.b;
        h74 a = mzb.a();
        qz2 a2 = ume.a(e54.a, a, true);
        ye3 ye3Var = kr3.a;
        if (a2 != ye3Var && a2.get(pl2Var) == null) {
            a2 = a2.plus(ye3Var);
        }
        zl0 zl0Var = new zl0(a2, currentThread, a);
        zl0Var.R(b03.a, zl0Var, rv4Var);
        h74 h74Var = zl0Var.f;
        if (h74Var != null) {
            int i = h74.f;
            h74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = h74Var != null ? h74Var.h() : Long.MAX_VALUE;
                if (!(zl0Var.v() instanceof tu5)) {
                    Object a3 = cod.a(zl0Var.v());
                    xr2 xr2Var = a3 instanceof xr2 ? (xr2) a3 : null;
                    if (xr2Var == null) {
                        return a3;
                    }
                    throw xr2Var.a;
                }
                LockSupport.parkNanos(zl0Var, h);
            } finally {
                if (h74Var != null) {
                    int i2 = h74.f;
                    h74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        zl0Var.i(interruptedException);
        throw interruptedException;
    }
}

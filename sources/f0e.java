// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class f0e {
    public static Object a(gu4 gu4Var) {
        Thread currentThread = Thread.currentThread();
        tk2 tk2Var = tk2.b;
        f64 a = hwb.a();
        qy2 a2 = qje.a(c44.a, a, true);
        wd3 wd3Var = hq3.a;
        if (a2 != wd3Var && a2.get(tk2Var) == null) {
            a2 = a2.plus(wd3Var);
        }
        al0 al0Var = new al0(a2, currentThread, a);
        al0Var.R(bz2.a, al0Var, gu4Var);
        f64 f64Var = al0Var.f;
        if (f64Var != null) {
            int i = f64.f;
            f64Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = f64Var != null ? f64Var.h() : Long.MAX_VALUE;
                if (!(al0Var.v() instanceof gs5)) {
                    Object a3 = wkd.a(al0Var.v());
                    br2 br2Var = a3 instanceof br2 ? (br2) a3 : null;
                    if (br2Var == null) {
                        return a3;
                    }
                    throw br2Var.a;
                }
                LockSupport.parkNanos(al0Var, h);
            } finally {
                if (f64Var != null) {
                    int i2 = f64.f;
                    f64Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        al0Var.i(interruptedException);
        throw interruptedException;
    }
}

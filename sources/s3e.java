// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class s3e {
    public static Object a(tv4 tv4Var) {
        Thread currentThread = Thread.currentThread();
        pl2 pl2Var = pl2.b;
        i74 a = rzb.a();
        tz2 a2 = cne.a(g54.a, a, true);
        af3 af3Var = lr3.a;
        if (a2 != af3Var && a2.get(pl2Var) == null) {
            a2 = a2.plus(af3Var);
        }
        yl0 yl0Var = new yl0(a2, currentThread, a);
        yl0Var.R(e03.a, yl0Var, tv4Var);
        i74 i74Var = yl0Var.f;
        if (i74Var != null) {
            int i = i74.f;
            i74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = i74Var != null ? i74Var.h() : Long.MAX_VALUE;
                if (!(yl0Var.v() instanceof uu5)) {
                    Object a3 = jod.a(yl0Var.v());
                    yr2 yr2Var = a3 instanceof yr2 ? (yr2) a3 : null;
                    if (yr2Var == null) {
                        return a3;
                    }
                    throw yr2Var.a;
                }
                LockSupport.parkNanos(yl0Var, h);
            } finally {
                if (i74Var != null) {
                    int i2 = i74.f;
                    i74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        yl0Var.i(interruptedException);
        throw interruptedException;
    }
}

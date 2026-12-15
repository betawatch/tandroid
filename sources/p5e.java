// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class p5e {
    public static Object a(hw4 hw4Var) {
        Thread currentThread = Thread.currentThread();
        bm2 bm2Var = bm2.b;
        y74 a = m1c.a();
        d03 a2 = fpe.a(v54.a, a, true);
        mf3 mf3Var = bs3.a;
        if (a2 != mf3Var && a2.get(bm2Var) == null) {
            a2 = a2.plus(mf3Var);
        }
        zl0 zl0Var = new zl0(a2, currentThread, a);
        zl0Var.R(o03.a, zl0Var, hw4Var);
        y74 y74Var = zl0Var.f;
        if (y74Var != null) {
            int i = y74.f;
            y74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = y74Var != null ? y74Var.h() : Long.MAX_VALUE;
                if (!(zl0Var.v() instanceof rv5)) {
                    Object a3 = gqd.a(zl0Var.v());
                    js2 js2Var = a3 instanceof js2 ? (js2) a3 : null;
                    if (js2Var == null) {
                        return a3;
                    }
                    throw js2Var.a;
                }
                LockSupport.parkNanos(zl0Var, h);
            } finally {
                if (y74Var != null) {
                    int i2 = y74.f;
                    y74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        zl0Var.i(interruptedException);
        throw interruptedException;
    }
}

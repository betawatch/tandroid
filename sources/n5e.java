// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class n5e {
    public static Object a(gw4 gw4Var) {
        Thread currentThread = Thread.currentThread();
        bm2 bm2Var = bm2.b;
        x74 a = k1c.a();
        d03 a2 = dpe.a(u54.a, a, true);
        mf3 mf3Var = as3.a;
        if (a2 != mf3Var && a2.get(bm2Var) == null) {
            a2 = a2.plus(mf3Var);
        }
        zl0 zl0Var = new zl0(a2, currentThread, a);
        zl0Var.R(o03.a, zl0Var, gw4Var);
        x74 x74Var = zl0Var.f;
        if (x74Var != null) {
            int i = x74.f;
            x74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = x74Var != null ? x74Var.h() : Long.MAX_VALUE;
                if (!(zl0Var.v() instanceof qv5)) {
                    Object a3 = eqd.a(zl0Var.v());
                    js2 js2Var = a3 instanceof js2 ? (js2) a3 : null;
                    if (js2Var == null) {
                        return a3;
                    }
                    throw js2Var.a;
                }
                LockSupport.parkNanos(zl0Var, h);
            } finally {
                if (x74Var != null) {
                    int i2 = x74.f;
                    x74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        zl0Var.i(interruptedException);
        throw interruptedException;
    }
}

// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class e1e {
    public static Object a(zu4 zu4Var) {
        Thread currentThread = Thread.currentThread();
        gl2 gl2Var = gl2.b;
        a74 a = zwb.a();
        jz2 a2 = oke.a(x44.a, a, true);
        pe3 pe3Var = cr3.a;
        if (a2 != pe3Var && a2.get(gl2Var) == null) {
            a2 = a2.plus(pe3Var);
        }
        ml0 ml0Var = new ml0(a2, currentThread, a);
        ml0Var.R(uz2.a, ml0Var, zu4Var);
        a74 a74Var = ml0Var.f;
        if (a74Var != null) {
            int i = a74.f;
            a74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = a74Var != null ? a74Var.h() : Long.MAX_VALUE;
                if (!(ml0Var.v() instanceof at5)) {
                    Object a3 = vld.a(ml0Var.v());
                    or2 or2Var = a3 instanceof or2 ? (or2) a3 : null;
                    if (or2Var == null) {
                        return a3;
                    }
                    throw or2Var.a;
                }
                LockSupport.parkNanos(ml0Var, h);
            } finally {
                if (a74Var != null) {
                    int i2 = a74.f;
                    a74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        ml0Var.i(interruptedException);
        throw interruptedException;
    }
}

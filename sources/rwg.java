// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rwg {
    public static Object a(lx4 lx4Var) {
        Thread currentThread = Thread.currentThread();
        fm5 fm5Var = fm5.b;
        g84 a = cpe.a();
        jz2 a2 = qhh.a(a64.a, a, true);
        kf3 kf3Var = rs3.a;
        if (a2 != kf3Var && a2.get(fm5Var) == null) {
            a2 = a2.plus(kf3Var);
        }
        qm0 qm0Var = new qm0(a2, currentThread, a);
        qm0Var.R(uz2.a, qm0Var, lx4Var);
        g84 g84Var = qm0Var.f;
        if (g84Var != null) {
            int i = g84.f;
            g84Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                long l = g84Var != null ? g84Var.l() : Long.MAX_VALUE;
                if (!(qm0Var.v() instanceof zv5)) {
                    Object a3 = ogg.a(qm0Var.v());
                    vr2 vr2Var = a3 instanceof vr2 ? (vr2) a3 : null;
                    if (vr2Var == null) {
                        return a3;
                    }
                    throw vr2Var.a;
                }
                LockSupport.parkNanos(qm0Var, l);
            } finally {
                if (g84Var != null) {
                    int i2 = g84.f;
                    g84Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        qm0Var.i(interruptedException);
        throw interruptedException;
    }
}

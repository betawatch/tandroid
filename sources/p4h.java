// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class p4h {
    public static Object a(bt4 bt4Var) {
        Thread currentThread = Thread.currentThread();
        fh5 fh5Var = fh5.b;
        n44 a = cye.a();
        uw2 a2 = oqh.a(j24.a, a, true);
        oc3 oc3Var = sp3.a;
        if (a2 != oc3Var && a2.get(fh5Var) == null) {
            a2 = a2.plus(oc3Var);
        }
        hm0 hm0Var = new hm0(a2, currentThread, a);
        hm0Var.R(fx2.a, hm0Var, bt4Var);
        n44 n44Var = hm0Var.f;
        if (n44Var != null) {
            int i = n44.f;
            n44Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                long l = n44Var != null ? n44Var.l() : Long.MAX_VALUE;
                if (!(hm0Var.v() instanceof rq5)) {
                    Object a3 = yng.a(hm0Var.v());
                    jp2 jp2Var = a3 instanceof jp2 ? (jp2) a3 : null;
                    if (jp2Var == null) {
                        return a3;
                    }
                    throw jp2Var.a;
                }
                LockSupport.parkNanos(hm0Var, l);
            } finally {
                if (n44Var != null) {
                    int i2 = n44.f;
                    n44Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        hm0Var.i(interruptedException);
        throw interruptedException;
    }
}

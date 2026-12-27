// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tw7 extends vb6 implements w05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // w05
    public final Object invoke(Object obj) {
        Object nm1Var;
        qm1 qm1Var;
        rde rdeVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        rde rdeVar2 = rde.a;
        p13 p13Var = null;
        switch (b) {
            case 0:
                if (i46.a((String) obj, ((File) serializable).getName())) {
                    s59 s59Var = (s59) obj2;
                    Object d = s59Var.d(rdeVar2);
                    if (!(d instanceof om1)) {
                        break;
                    } else {
                        Object obj3 = ((pm1) h2g.a(new hl1(s59Var, p13Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((id3) serializable).invoke(th);
                u31 u31Var = (u31) ((ira) obj2).d;
                u31Var.c(th, false);
                do {
                    u31Var.getClass();
                    Unsafe unsafe = cz.a;
                    long longVolatile = unsafe.getLongVolatile(u31Var, u31.y);
                    long longVolatile2 = unsafe.getLongVolatile(u31Var, u31.I);
                    if (u31Var.r(longVolatile2, true)) {
                        nm1Var = new nm1(u31Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        om1 om1Var = pm1.b;
                        if (longVolatile < j) {
                            Object obj4 = w31.k;
                            qm1 qm1Var2 = (qm1) unsafe.getObjectVolatile(u31Var, u31.x);
                            while (true) {
                                if (u31Var.s()) {
                                    nm1Var = new nm1(u31Var.k());
                                } else {
                                    long andIncrement = u31.c.getAndIncrement(u31Var);
                                    long j2 = w31.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (qm1Var2.d != j3) {
                                        qm1 h = u31Var.h(j3, qm1Var2);
                                        if (h != null) {
                                            qm1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        qm1Var = qm1Var2;
                                    }
                                    nm1Var = u31Var.C(qm1Var, i, andIncrement, obj4);
                                    qm1Var2 = qm1Var;
                                    if (nm1Var == w31.m) {
                                        gve gveVar = obj4 instanceof gve ? (gve) obj4 : null;
                                        if (gveVar != null) {
                                            gveVar.a(qm1Var2, i);
                                        }
                                        u31Var.F(andIncrement);
                                        qm1Var2.i();
                                    } else if (nm1Var == w31.o) {
                                        if (andIncrement < u31Var.o()) {
                                            qm1Var2.b();
                                        }
                                    } else if (nm1Var != w31.n) {
                                        qm1Var2.b();
                                    } else {
                                        dld.b("unexpected");
                                        nm1Var = null;
                                    }
                                }
                            }
                        }
                        nm1Var = om1Var;
                    }
                    if (nm1Var instanceof om1) {
                        nm1Var = null;
                    }
                    if (nm1Var != null) {
                        ((mg7) nm1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        rdeVar = rdeVar2;
                    } else {
                        rdeVar = null;
                    }
                } while (rdeVar != null);
        }
        return rdeVar2;
    }
}

// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tq7 extends c66 implements aw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tq7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        Object wk1Var;
        zk1 zk1Var;
        emc emcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        emc emcVar2 = emc.a;
        nz2 nz2Var = null;
        switch (b) {
            case 0:
                if (ry5.a((String) obj, ((File) serializable).getName())) {
                    fz8 fz8Var = (fz8) obj2;
                    Object d = fz8Var.d(emcVar2);
                    if (!(d instanceof xk1)) {
                        break;
                    } else {
                        Object obj3 = ((yk1) s8e.a(new rj1(fz8Var, nz2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((bb3) serializable).invoke(th);
                f21 f21Var = (f21) ((yja) obj2).d;
                f21Var.c(th, false);
                do {
                    f21Var.getClass();
                    Unsafe unsafe = cy.a;
                    long longVolatile = unsafe.getLongVolatile(f21Var, f21.y);
                    long longVolatile2 = unsafe.getLongVolatile(f21Var, f21.F);
                    if (f21Var.r(longVolatile2, true)) {
                        wk1Var = new wk1(f21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        xk1 xk1Var = yk1.b;
                        if (longVolatile < j) {
                            Object obj4 = h21.k;
                            zk1 zk1Var2 = (zk1) unsafe.getObjectVolatile(f21Var, f21.x);
                            while (true) {
                                if (f21Var.s()) {
                                    wk1Var = new wk1(f21Var.k());
                                } else {
                                    long andIncrement = f21.c.getAndIncrement(f21Var);
                                    long j2 = h21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (zk1Var2.d != j3) {
                                        zk1 h = f21Var.h(j3, zk1Var2);
                                        if (h != null) {
                                            zk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        zk1Var = zk1Var2;
                                    }
                                    wk1Var = f21Var.C(zk1Var, i, andIncrement, obj4);
                                    zk1Var2 = zk1Var;
                                    if (wk1Var == h21.m) {
                                        l2d l2dVar = obj4 instanceof l2d ? (l2d) obj4 : null;
                                        if (l2dVar != null) {
                                            l2dVar.a(zk1Var2, i);
                                        }
                                        f21Var.F(andIncrement);
                                        zk1Var2.i();
                                    } else if (wk1Var == h21.o) {
                                        if (andIncrement < f21Var.o()) {
                                            zk1Var2.b();
                                        }
                                    } else if (wk1Var != h21.n) {
                                        zk1Var2.b();
                                    } else {
                                        cub.b("unexpected");
                                        wk1Var = null;
                                    }
                                }
                            }
                        }
                        wk1Var = xk1Var;
                    }
                    if (wk1Var instanceof xk1) {
                        wk1Var = null;
                    }
                    if (wk1Var != null) {
                        ((ua7) wk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        emcVar = emcVar2;
                    } else {
                        emcVar = null;
                    }
                } while (emcVar != null);
        }
        return emcVar2;
    }
}

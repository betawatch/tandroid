// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pn7 extends h36 implements vu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        Object ok1Var;
        rk1 rk1Var;
        vgc vgcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        vgc vgcVar2 = vgc.a;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                if (yv5.a((String) obj, ((File) serializable).getName())) {
                    jv8 jv8Var = (jv8) obj2;
                    Object d = jv8Var.d(vgcVar2);
                    if (!(d instanceof pk1)) {
                        break;
                    } else {
                        Object obj3 = ((qk1) u2e.a(new jj1(jv8Var, wy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((ka3) serializable).invoke(th);
                y11 y11Var = (y11) ((s6d) obj2).d;
                y11Var.c(th, false);
                do {
                    y11Var.getClass();
                    Unsafe unsafe = rx.a;
                    long longVolatile = unsafe.getLongVolatile(y11Var, y11.y);
                    long longVolatile2 = unsafe.getLongVolatile(y11Var, y11.F);
                    if (y11Var.r(longVolatile2, true)) {
                        ok1Var = new ok1(y11Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        pk1 pk1Var = qk1.b;
                        if (longVolatile < j) {
                            Object obj4 = a21.k;
                            rk1 rk1Var2 = (rk1) unsafe.getObjectVolatile(y11Var, y11.x);
                            while (true) {
                                if (y11Var.s()) {
                                    ok1Var = new ok1(y11Var.k());
                                } else {
                                    long andIncrement = y11.c.getAndIncrement(y11Var);
                                    long j2 = a21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (rk1Var2.d != j3) {
                                        rk1 h = y11Var.h(j3, rk1Var2);
                                        if (h != null) {
                                            rk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        rk1Var = rk1Var2;
                                    }
                                    ok1Var = y11Var.C(rk1Var, i, andIncrement, obj4);
                                    rk1Var2 = rk1Var;
                                    if (ok1Var == a21.m) {
                                        gwc gwcVar = obj4 instanceof gwc ? (gwc) obj4 : null;
                                        if (gwcVar != null) {
                                            gwcVar.a(rk1Var2, i);
                                        }
                                        y11Var.F(andIncrement);
                                        rk1Var2.i();
                                    } else if (ok1Var == a21.o) {
                                        if (andIncrement < y11Var.o()) {
                                            rk1Var2.b();
                                        }
                                    } else if (ok1Var != a21.n) {
                                        rk1Var2.b();
                                    } else {
                                        xob.c("unexpected");
                                        ok1Var = null;
                                    }
                                }
                            }
                        }
                        ok1Var = pk1Var;
                    }
                    if (ok1Var instanceof pk1) {
                        ok1Var = null;
                    }
                    if (ok1Var != null) {
                        ((t77) ok1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        vgcVar = vgcVar2;
                    } else {
                        vgcVar = null;
                    }
                } while (vgcVar != null);
        }
        return vgcVar2;
    }
}

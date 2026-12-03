// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dn7 extends w26 implements lu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        Object ok1Var;
        rk1 rk1Var;
        ffc ffcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        ffc ffcVar2 = ffc.a;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                if (ov5.a((String) obj, ((File) serializable).getName())) {
                    au8 au8Var = (au8) obj2;
                    Object d = au8Var.d(ffcVar2);
                    if (!(d instanceof pk1)) {
                        break;
                    } else {
                        Object obj3 = ((qk1) e1e.a(new jj1(au8Var, wy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((ka3) serializable).invoke(th);
                x11 x11Var = (x11) ((c5d) obj2).d;
                x11Var.c(th, false);
                do {
                    x11Var.getClass();
                    Unsafe unsafe = qx.a;
                    long longVolatile = unsafe.getLongVolatile(x11Var, x11.y);
                    long longVolatile2 = unsafe.getLongVolatile(x11Var, x11.F);
                    if (x11Var.r(longVolatile2, true)) {
                        ok1Var = new ok1(x11Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        pk1 pk1Var = qk1.b;
                        if (longVolatile < j) {
                            Object obj4 = z11.k;
                            rk1 rk1Var2 = (rk1) unsafe.getObjectVolatile(x11Var, x11.x);
                            while (true) {
                                if (x11Var.s()) {
                                    ok1Var = new ok1(x11Var.k());
                                } else {
                                    long andIncrement = x11.c.getAndIncrement(x11Var);
                                    long j2 = z11.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (rk1Var2.d != j3) {
                                        rk1 h = x11Var.h(j3, rk1Var2);
                                        if (h != null) {
                                            rk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        rk1Var = rk1Var2;
                                    }
                                    ok1Var = x11Var.C(rk1Var, i, andIncrement, obj4);
                                    rk1Var2 = rk1Var;
                                    if (ok1Var == z11.m) {
                                        quc qucVar = obj4 instanceof quc ? (quc) obj4 : null;
                                        if (qucVar != null) {
                                            qucVar.a(rk1Var2, i);
                                        }
                                        x11Var.F(andIncrement);
                                        rk1Var2.i();
                                    } else if (ok1Var == z11.o) {
                                        if (andIncrement < x11Var.o()) {
                                            rk1Var2.b();
                                        }
                                    } else if (ok1Var != z11.n) {
                                        rk1Var2.b();
                                    } else {
                                        jnb.g("unexpected");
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
                        ((h77) ok1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        ffcVar = ffcVar2;
                    } else {
                        ffcVar = null;
                    }
                } while (ffcVar != null);
        }
        return ffcVar2;
    }
}

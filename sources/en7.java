// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class en7 extends y26 implements nu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        Object pk1Var;
        sk1 sk1Var;
        gfc gfcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        gfc gfcVar2 = gfc.a;
        xy2 xy2Var = null;
        switch (b) {
            case 0:
                if (qv5.a((String) obj, ((File) serializable).getName())) {
                    bu8 bu8Var = (bu8) obj2;
                    Object d = bu8Var.d(gfcVar2);
                    if (!(d instanceof qk1)) {
                        break;
                    } else {
                        Object obj3 = ((rk1) e1e.a(new kj1(bu8Var, xy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((la3) serializable).invoke(th);
                y11 y11Var = (y11) ((d5d) obj2).d;
                y11Var.c(th, false);
                do {
                    y11Var.getClass();
                    Unsafe unsafe = rx.a;
                    long longVolatile = unsafe.getLongVolatile(y11Var, y11.y);
                    long longVolatile2 = unsafe.getLongVolatile(y11Var, y11.F);
                    if (y11Var.r(longVolatile2, true)) {
                        pk1Var = new pk1(y11Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        qk1 qk1Var = rk1.b;
                        if (longVolatile < j) {
                            Object obj4 = a21.k;
                            sk1 sk1Var2 = (sk1) unsafe.getObjectVolatile(y11Var, y11.x);
                            while (true) {
                                if (y11Var.s()) {
                                    pk1Var = new pk1(y11Var.k());
                                } else {
                                    long andIncrement = y11.c.getAndIncrement(y11Var);
                                    long j2 = a21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (sk1Var2.d != j3) {
                                        sk1 h = y11Var.h(j3, sk1Var2);
                                        if (h != null) {
                                            sk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        sk1Var = sk1Var2;
                                    }
                                    pk1Var = y11Var.C(sk1Var, i, andIncrement, obj4);
                                    sk1Var2 = sk1Var;
                                    if (pk1Var == a21.m) {
                                        ruc rucVar = obj4 instanceof ruc ? (ruc) obj4 : null;
                                        if (rucVar != null) {
                                            rucVar.a(sk1Var2, i);
                                        }
                                        y11Var.F(andIncrement);
                                        sk1Var2.i();
                                    } else if (pk1Var == a21.o) {
                                        if (andIncrement < y11Var.o()) {
                                            sk1Var2.b();
                                        }
                                    } else if (pk1Var != a21.n) {
                                        sk1Var2.b();
                                    } else {
                                        knb.g("unexpected");
                                        pk1Var = null;
                                    }
                                }
                            }
                        }
                        pk1Var = qk1Var;
                    }
                    if (pk1Var instanceof qk1) {
                        pk1Var = null;
                    }
                    if (pk1Var != null) {
                        ((j77) pk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        gfcVar = gfcVar2;
                    } else {
                        gfcVar = null;
                    }
                } while (gfcVar != null);
        }
        return gfcVar2;
    }
}

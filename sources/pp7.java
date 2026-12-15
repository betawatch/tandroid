// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pp7 extends o56 implements tv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pp7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        Object zk1Var;
        cl1 cl1Var;
        ojc ojcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        ojc ojcVar2 = ojc.a;
        qz2 qz2Var = null;
        switch (b) {
            case 0:
                if (ey5.a((String) obj, ((File) serializable).getName())) {
                    ox8 ox8Var = (ox8) obj2;
                    Object d = ox8Var.d(ojcVar2);
                    if (!(d instanceof al1)) {
                        break;
                    } else {
                        Object obj3 = ((bl1) p5e.a(new uj1(ox8Var, qz2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((gb3) serializable).invoke(th);
                i21 i21Var = (i21) ((aia) obj2).d;
                i21Var.c(th, false);
                do {
                    i21Var.getClass();
                    Unsafe unsafe = cy.a;
                    long longVolatile = unsafe.getLongVolatile(i21Var, i21.y);
                    long longVolatile2 = unsafe.getLongVolatile(i21Var, i21.F);
                    if (i21Var.r(longVolatile2, true)) {
                        zk1Var = new zk1(i21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        al1 al1Var = bl1.b;
                        if (longVolatile < j) {
                            Object obj4 = k21.k;
                            cl1 cl1Var2 = (cl1) unsafe.getObjectVolatile(i21Var, i21.x);
                            while (true) {
                                if (i21Var.s()) {
                                    zk1Var = new zk1(i21Var.k());
                                } else {
                                    long andIncrement = i21.c.getAndIncrement(i21Var);
                                    long j2 = k21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (cl1Var2.d != j3) {
                                        cl1 h = i21Var.h(j3, cl1Var2);
                                        if (h != null) {
                                            cl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        cl1Var = cl1Var2;
                                    }
                                    zk1Var = i21Var.C(cl1Var, i, andIncrement, obj4);
                                    cl1Var2 = cl1Var;
                                    if (zk1Var == k21.m) {
                                        czc czcVar = obj4 instanceof czc ? (czc) obj4 : null;
                                        if (czcVar != null) {
                                            czcVar.a(cl1Var2, i);
                                        }
                                        i21Var.F(andIncrement);
                                        cl1Var2.i();
                                    } else if (zk1Var == k21.o) {
                                        if (andIncrement < i21Var.o()) {
                                            cl1Var2.b();
                                        }
                                    } else if (zk1Var != k21.n) {
                                        cl1Var2.b();
                                    } else {
                                        trb.b("unexpected");
                                        zk1Var = null;
                                    }
                                }
                            }
                        }
                        zk1Var = al1Var;
                    }
                    if (zk1Var instanceof al1) {
                        zk1Var = null;
                    }
                    if (zk1Var != null) {
                        ((q97) zk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        ojcVar = ojcVar2;
                    } else {
                        ojcVar = null;
                    }
                } while (ojcVar != null);
        }
        return ojcVar2;
    }
}

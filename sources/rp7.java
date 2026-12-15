// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rp7 extends q56 implements vv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rp7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // vv4
    public final Object invoke(Object obj) {
        Object zk1Var;
        cl1 cl1Var;
        qjc qjcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        qjc qjcVar2 = qjc.a;
        qz2 qz2Var = null;
        switch (b) {
            case 0:
                if (gy5.a((String) obj, ((File) serializable).getName())) {
                    qx8 qx8Var = (qx8) obj2;
                    Object d = qx8Var.d(qjcVar2);
                    if (!(d instanceof al1)) {
                        break;
                    } else {
                        Object obj3 = ((bl1) r5e.a(new uj1(qx8Var, qz2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((gb3) serializable).invoke(th);
                i21 i21Var = (i21) ((cia) obj2).d;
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
                                        ezc ezcVar = obj4 instanceof ezc ? (ezc) obj4 : null;
                                        if (ezcVar != null) {
                                            ezcVar.a(cl1Var2, i);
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
                                        vrb.b("unexpected");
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
                        ((s97) zk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        qjcVar = qjcVar2;
                    } else {
                        qjcVar = null;
                    }
                } while (qjcVar != null);
        }
        return qjcVar2;
    }
}

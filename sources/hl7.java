// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hl7 extends x06 implements ws4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hl7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        Object nk1Var;
        qk1 qk1Var;
        icc iccVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        icc iccVar2 = icc.a;
        fy2 fy2Var = null;
        switch (b) {
            case 0:
                if (pt5.a((String) obj, ((File) serializable).getName())) {
                    gr8 gr8Var = (gr8) obj2;
                    Object d = gr8Var.d(iccVar2);
                    if (!(d instanceof ok1)) {
                        break;
                    } else {
                        Object obj3 = ((pk1) pxd.a(new ij1(gr8Var, fy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((t93) serializable).invoke(th);
                z11 z11Var = (z11) ((t1d) obj2).d;
                z11Var.c(th, false);
                do {
                    z11Var.getClass();
                    Unsafe unsafe = fy.a;
                    long longVolatile = unsafe.getLongVolatile(z11Var, z11.y);
                    long longVolatile2 = unsafe.getLongVolatile(z11Var, z11.F);
                    if (z11Var.r(longVolatile2, true)) {
                        nk1Var = new nk1(z11Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        ok1 ok1Var = pk1.b;
                        if (longVolatile < j) {
                            Object obj4 = b21.k;
                            qk1 qk1Var2 = (qk1) unsafe.getObjectVolatile(z11Var, z11.x);
                            while (true) {
                                if (z11Var.s()) {
                                    nk1Var = new nk1(z11Var.k());
                                } else {
                                    long andIncrement = z11.c.getAndIncrement(z11Var);
                                    long j2 = b21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (qk1Var2.d != j3) {
                                        qk1 h = z11Var.h(j3, qk1Var2);
                                        if (h != null) {
                                            qk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        qk1Var = qk1Var2;
                                    }
                                    nk1Var = z11Var.C(qk1Var, i, andIncrement, obj4);
                                    qk1Var2 = qk1Var;
                                    if (nk1Var == b21.m) {
                                        rrc rrcVar = obj4 instanceof rrc ? (rrc) obj4 : null;
                                        if (rrcVar != null) {
                                            rrcVar.a(qk1Var2, i);
                                        }
                                        z11Var.F(andIncrement);
                                        qk1Var2.i();
                                    } else if (nk1Var == b21.o) {
                                        if (andIncrement < z11Var.o()) {
                                            qk1Var2.b();
                                        }
                                    } else if (nk1Var != b21.n) {
                                        qk1Var2.b();
                                    } else {
                                        okb.g("unexpected");
                                        nk1Var = null;
                                    }
                                }
                            }
                        }
                        nk1Var = ok1Var;
                    }
                    if (nk1Var instanceof ok1) {
                        nk1Var = null;
                    }
                    if (nk1Var != null) {
                        ((i57) nk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        iccVar = iccVar2;
                    } else {
                        iccVar = null;
                    }
                } while (iccVar != null);
        }
        return iccVar2;
    }
}

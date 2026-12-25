// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jw7 extends ac6 implements a15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // a15
    public final Object invoke(Object obj) {
        Object rm1Var;
        um1 um1Var;
        etc etcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        etc etcVar2 = etc.a;
        v13 v13Var = null;
        switch (b) {
            case 0:
                if (n46.a((String) obj, ((File) serializable).getName())) {
                    y49 y49Var = (y49) obj2;
                    Object d = y49Var.d(etcVar2);
                    if (!(d instanceof sm1)) {
                        break;
                    } else {
                        Object obj3 = ((tm1) she.a(new ll1(y49Var, v13Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((od3) serializable).invoke(th);
                y31 y31Var = (y31) ((fld) obj2).d;
                y31Var.c(th, false);
                do {
                    y31Var.getClass();
                    Unsafe unsafe = ez.a;
                    long longVolatile = unsafe.getLongVolatile(y31Var, y31.y);
                    long longVolatile2 = unsafe.getLongVolatile(y31Var, y31.I);
                    if (y31Var.r(longVolatile2, true)) {
                        rm1Var = new rm1(y31Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        sm1 sm1Var = tm1.b;
                        if (longVolatile < j) {
                            Object obj4 = a41.k;
                            um1 um1Var2 = (um1) unsafe.getObjectVolatile(y31Var, y31.x);
                            while (true) {
                                if (y31Var.s()) {
                                    rm1Var = new rm1(y31Var.k());
                                } else {
                                    long andIncrement = y31.c.getAndIncrement(y31Var);
                                    long j2 = a41.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (um1Var2.d != j3) {
                                        um1 h = y31Var.h(j3, um1Var2);
                                        if (h != null) {
                                            um1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        um1Var = um1Var2;
                                    }
                                    rm1Var = y31Var.C(um1Var, i, andIncrement, obj4);
                                    um1Var2 = um1Var;
                                    if (rm1Var == a41.m) {
                                        pad padVar = obj4 instanceof pad ? (pad) obj4 : null;
                                        if (padVar != null) {
                                            padVar.a(um1Var2, i);
                                        }
                                        y31Var.F(andIncrement);
                                        um1Var2.i();
                                    } else if (rm1Var == a41.o) {
                                        if (andIncrement < y31Var.o()) {
                                            um1Var2.b();
                                        }
                                    } else if (rm1Var != a41.n) {
                                        um1Var2.b();
                                    } else {
                                        qac.g("unexpected");
                                        rm1Var = null;
                                    }
                                }
                            }
                        }
                        rm1Var = sm1Var;
                    }
                    if (rm1Var instanceof sm1) {
                        rm1Var = null;
                    }
                    if (rm1Var != null) {
                        ((gg7) rm1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        etcVar = etcVar2;
                    } else {
                        etcVar = null;
                    }
                } while (etcVar != null);
        }
        return etcVar2;
    }
}

// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mk7 extends c06 implements rs4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        Object pj1Var;
        sj1 sj1Var;
        xbc xbcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        xbc xbcVar2 = xbc.a;
        ix2 ix2Var = null;
        switch (b) {
            case 0:
                if (us5.a((String) obj, ((File) serializable).getName())) {
                    yq8 yq8Var = (yq8) obj2;
                    Object d = yq8Var.d(xbcVar2);
                    if (!(d instanceof qj1)) {
                        break;
                    } else {
                        Object obj3 = ((rj1) vwd.a(new ki1(yq8Var, ix2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((u83) serializable).invoke(th);
                a11 a11Var = (a11) ((i1d) obj2).d;
                a11Var.c(th, false);
                do {
                    a11Var.getClass();
                    Unsafe unsafe = ex.a;
                    long longVolatile = unsafe.getLongVolatile(a11Var, a11.y);
                    long longVolatile2 = unsafe.getLongVolatile(a11Var, a11.F);
                    if (a11Var.r(longVolatile2, true)) {
                        pj1Var = new pj1(a11Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        qj1 qj1Var = rj1.b;
                        if (longVolatile < j) {
                            Object obj4 = c11.k;
                            sj1 sj1Var2 = (sj1) unsafe.getObjectVolatile(a11Var, a11.x);
                            while (true) {
                                if (a11Var.s()) {
                                    pj1Var = new pj1(a11Var.k());
                                } else {
                                    long andIncrement = a11.c.getAndIncrement(a11Var);
                                    long j2 = c11.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (sj1Var2.d != j3) {
                                        sj1 h = a11Var.h(j3, sj1Var2);
                                        if (h != null) {
                                            sj1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        sj1Var = sj1Var2;
                                    }
                                    pj1Var = a11Var.C(sj1Var, i, andIncrement, obj4);
                                    sj1Var2 = sj1Var;
                                    if (pj1Var == c11.m) {
                                        hrc hrcVar = obj4 instanceof hrc ? (hrc) obj4 : null;
                                        if (hrcVar != null) {
                                            hrcVar.a(sj1Var2, i);
                                        }
                                        a11Var.F(andIncrement);
                                        sj1Var2.i();
                                    } else if (pj1Var == c11.o) {
                                        if (andIncrement < a11Var.o()) {
                                            sj1Var2.b();
                                        }
                                    } else if (pj1Var != c11.n) {
                                        sj1Var2.b();
                                    } else {
                                        wtb.i("unexpected");
                                        pj1Var = null;
                                    }
                                }
                            }
                        }
                        pj1Var = qj1Var;
                    }
                    if (pj1Var instanceof qj1) {
                        pj1Var = null;
                    }
                    if (pj1Var != null) {
                        ((o47) pj1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        xbcVar = xbcVar2;
                    } else {
                        xbcVar = null;
                    }
                } while (xbcVar != null);
        }
        return xbcVar2;
    }
}

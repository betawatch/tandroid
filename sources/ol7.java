// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ol7 extends f16 implements ws4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ol7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        Object pj1Var;
        sj1 sj1Var;
        edc edcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        edc edcVar2 = edc.a;
        kx2 kx2Var = null;
        switch (b) {
            case 0:
                if (xt5.a((String) obj, ((File) serializable).getName())) {
                    hs8 hs8Var = (hs8) obj2;
                    Object d = hs8Var.d(edcVar2);
                    if (!(d instanceof qj1)) {
                        break;
                    } else {
                        Object obj3 = ((rj1) bzd.a(new ki1(hs8Var, kx2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((x83) serializable).invoke(th);
                a11 a11Var = (a11) ((a3d) obj2).d;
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
                                        rsc rscVar = obj4 instanceof rsc ? (rsc) obj4 : null;
                                        if (rscVar != null) {
                                            rscVar.a(sj1Var2, i);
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
                                        llb.g("unexpected");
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
                        ((q57) pj1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        edcVar = edcVar2;
                    } else {
                        edcVar = null;
                    }
                } while (edcVar != null);
        }
        return edcVar2;
    }
}

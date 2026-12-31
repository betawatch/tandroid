// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class om7 extends n26 implements hu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        Object kk1Var;
        nk1 nk1Var;
        fgf fgfVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        fgf fgfVar2 = fgf.a;
        hx2 hx2Var = null;
        switch (b) {
            case 0:
                if (lv5.a((String) obj, ((File) serializable).getName())) {
                    vt8 vt8Var = (vt8) obj2;
                    Object d = vt8Var.d(fgfVar2);
                    if (!(d instanceof lk1)) {
                        break;
                    } else {
                        Object obj3 = ((mk1) v4h.a(new gj1(vt8Var, hx2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((x83) serializable).invoke(th);
                h21 h21Var = (h21) ((r7g) obj2).c;
                h21Var.c(th, false);
                do {
                    h21Var.getClass();
                    Unsafe unsafe = jy.a;
                    long longVolatile = unsafe.getLongVolatile(h21Var, h21.y);
                    long longVolatile2 = unsafe.getLongVolatile(h21Var, h21.I);
                    if (h21Var.r(longVolatile2, true)) {
                        kk1Var = new kk1(h21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        lk1 lk1Var = mk1.b;
                        if (longVolatile < j) {
                            Object obj4 = j21.k;
                            nk1 nk1Var2 = (nk1) unsafe.getObjectVolatile(h21Var, h21.x);
                            while (true) {
                                if (h21Var.s()) {
                                    kk1Var = new kk1(h21Var.k());
                                } else {
                                    long andIncrement = h21.c.getAndIncrement(h21Var);
                                    long j2 = j21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (nk1Var2.d != j3) {
                                        nk1 h = h21Var.h(j3, nk1Var2);
                                        if (h != null) {
                                            nk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        nk1Var = nk1Var2;
                                    }
                                    kk1Var = h21Var.C(nk1Var, i, andIncrement, obj4);
                                    nk1Var2 = nk1Var;
                                    if (kk1Var == j21.m) {
                                        qxf qxfVar = obj4 instanceof qxf ? (qxf) obj4 : null;
                                        if (qxfVar != null) {
                                            qxfVar.a(nk1Var2, i);
                                        }
                                        h21Var.F(andIncrement);
                                        nk1Var2.i();
                                    } else if (kk1Var == j21.o) {
                                        if (andIncrement < h21Var.o()) {
                                            nk1Var2.b();
                                        }
                                    } else if (kk1Var != j21.n) {
                                        nk1Var2.b();
                                    } else {
                                        une.b("unexpected");
                                        kk1Var = null;
                                    }
                                }
                            }
                        }
                        kk1Var = lk1Var;
                    }
                    if (kk1Var instanceof lk1) {
                        kk1Var = null;
                    }
                    if (kk1Var != null) {
                        ((u67) kk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        fgfVar = fgfVar2;
                    } else {
                        fgfVar = null;
                    }
                } while (fgfVar != null);
        }
        return fgfVar2;
    }
}

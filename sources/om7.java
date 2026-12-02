// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class om7 extends c26 implements st4 {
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

    @Override // st4
    public final Object invoke(Object obj) {
        Object bk1Var;
        ek1 ek1Var;
        lec lecVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        lec lecVar2 = lec.a;
        dy2 dy2Var = null;
        switch (b) {
            case 0:
                if (uu5.a((String) obj, ((File) serializable).getName())) {
                    lt8 lt8Var = (lt8) obj2;
                    Object d = lt8Var.d(lecVar2);
                    if (!(d instanceof ck1)) {
                        break;
                    } else {
                        Object obj3 = ((dk1) f0e.a(new wi1(lt8Var, dy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((r93) serializable).invoke(th);
                l11 l11Var = (l11) ((e4d) obj2).d;
                l11Var.c(th, false);
                do {
                    l11Var.getClass();
                    Unsafe unsafe = dx.a;
                    long longVolatile = unsafe.getLongVolatile(l11Var, l11.y);
                    long longVolatile2 = unsafe.getLongVolatile(l11Var, l11.F);
                    if (l11Var.r(longVolatile2, true)) {
                        bk1Var = new bk1(l11Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        ck1 ck1Var = dk1.b;
                        if (longVolatile < j) {
                            Object obj4 = n11.k;
                            ek1 ek1Var2 = (ek1) unsafe.getObjectVolatile(l11Var, l11.x);
                            while (true) {
                                if (l11Var.s()) {
                                    bk1Var = new bk1(l11Var.k());
                                } else {
                                    long andIncrement = l11.c.getAndIncrement(l11Var);
                                    long j2 = n11.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (ek1Var2.d != j3) {
                                        ek1 h = l11Var.h(j3, ek1Var2);
                                        if (h != null) {
                                            ek1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        ek1Var = ek1Var2;
                                    }
                                    bk1Var = l11Var.C(ek1Var, i, andIncrement, obj4);
                                    ek1Var2 = ek1Var;
                                    if (bk1Var == n11.m) {
                                        wtc wtcVar = obj4 instanceof wtc ? (wtc) obj4 : null;
                                        if (wtcVar != null) {
                                            wtcVar.a(ek1Var2, i);
                                        }
                                        l11Var.F(andIncrement);
                                        ek1Var2.i();
                                    } else if (bk1Var == n11.o) {
                                        if (andIncrement < l11Var.o()) {
                                            ek1Var2.b();
                                        }
                                    } else if (bk1Var != n11.n) {
                                        ek1Var2.b();
                                    } else {
                                        rmb.g("unexpected");
                                        bk1Var = null;
                                    }
                                }
                            }
                        }
                        bk1Var = ck1Var;
                    }
                    if (bk1Var instanceof ck1) {
                        bk1Var = null;
                    }
                    if (bk1Var != null) {
                        ((o67) bk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        lecVar = lecVar2;
                    } else {
                        lecVar = null;
                    }
                } while (lecVar != null);
        }
        return lecVar2;
    }
}

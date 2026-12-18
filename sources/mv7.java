// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mv7 extends va6 implements xz4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mv7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        Object vl1Var;
        yl1 yl1Var;
        fsc fscVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        fsc fscVar2 = fsc.a;
        v03 v03Var = null;
        switch (b) {
            case 0:
                if (j36.a((String) obj, ((File) serializable).getName())) {
                    i49 i49Var = (i49) obj2;
                    Object d = i49Var.d(fscVar2);
                    if (!(d instanceof wl1)) {
                        break;
                    } else {
                        Object obj3 = ((xl1) ige.a(new ok1(i49Var, v03Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((mc3) serializable).invoke(th);
                a31 a31Var = (a31) ((zjd) obj2).d;
                a31Var.c(th, false);
                do {
                    a31Var.getClass();
                    Unsafe unsafe = ey.a;
                    long longVolatile = unsafe.getLongVolatile(a31Var, a31.y);
                    long longVolatile2 = unsafe.getLongVolatile(a31Var, a31.I);
                    if (a31Var.r(longVolatile2, true)) {
                        vl1Var = new vl1(a31Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        wl1 wl1Var = xl1.b;
                        if (longVolatile < j) {
                            Object obj4 = c31.k;
                            yl1 yl1Var2 = (yl1) unsafe.getObjectVolatile(a31Var, a31.x);
                            while (true) {
                                if (a31Var.s()) {
                                    vl1Var = new vl1(a31Var.k());
                                } else {
                                    long andIncrement = a31.c.getAndIncrement(a31Var);
                                    long j2 = c31.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (yl1Var2.d != j3) {
                                        yl1 h = a31Var.h(j3, yl1Var2);
                                        if (h != null) {
                                            yl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        yl1Var = yl1Var2;
                                    }
                                    vl1Var = a31Var.C(yl1Var, i, andIncrement, obj4);
                                    yl1Var2 = yl1Var;
                                    if (vl1Var == c31.m) {
                                        n9d n9dVar = obj4 instanceof n9d ? (n9d) obj4 : null;
                                        if (n9dVar != null) {
                                            n9dVar.a(yl1Var2, i);
                                        }
                                        a31Var.F(andIncrement);
                                        yl1Var2.i();
                                    } else if (vl1Var == c31.o) {
                                        if (andIncrement < a31Var.o()) {
                                            yl1Var2.b();
                                        }
                                    } else if (vl1Var != c31.n) {
                                        yl1Var2.b();
                                    } else {
                                        wzb.b("unexpected");
                                        vl1Var = null;
                                    }
                                }
                            }
                        }
                        vl1Var = wl1Var;
                    }
                    if (vl1Var instanceof wl1) {
                        vl1Var = null;
                    }
                    if (vl1Var != null) {
                        ((if7) vl1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        fscVar = fscVar2;
                    } else {
                        fscVar = null;
                    }
                } while (fscVar != null);
        }
        return fscVar2;
    }
}

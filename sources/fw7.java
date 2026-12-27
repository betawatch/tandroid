// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fw7 extends tb6 implements v05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        Object mm1Var;
        pm1 pm1Var;
        fce fceVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        fce fceVar2 = fce.a;
        o13 o13Var = null;
        switch (b) {
            case 0:
                if (g46.a((String) obj, ((File) serializable).getName())) {
                    t49 t49Var = (t49) obj2;
                    Object d = t49Var.d(fceVar2);
                    if (!(d instanceof nm1)) {
                        break;
                    } else {
                        Object obj3 = ((om1) t0g.a(new gl1(t49Var, o13Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((hd3) serializable).invoke(th);
                t31 t31Var = (t31) ((jqa) obj2).d;
                t31Var.c(th, false);
                do {
                    t31Var.getClass();
                    Unsafe unsafe = cz.a;
                    long longVolatile = unsafe.getLongVolatile(t31Var, t31.y);
                    long longVolatile2 = unsafe.getLongVolatile(t31Var, t31.I);
                    if (t31Var.r(longVolatile2, true)) {
                        mm1Var = new mm1(t31Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        nm1 nm1Var = om1.b;
                        if (longVolatile < j) {
                            Object obj4 = v31.k;
                            pm1 pm1Var2 = (pm1) unsafe.getObjectVolatile(t31Var, t31.x);
                            while (true) {
                                if (t31Var.s()) {
                                    mm1Var = new mm1(t31Var.k());
                                } else {
                                    long andIncrement = t31.c.getAndIncrement(t31Var);
                                    long j2 = v31.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (pm1Var2.d != j3) {
                                        pm1 h = t31Var.h(j3, pm1Var2);
                                        if (h != null) {
                                            pm1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        pm1Var = pm1Var2;
                                    }
                                    mm1Var = t31Var.C(pm1Var, i, andIncrement, obj4);
                                    pm1Var2 = pm1Var;
                                    if (mm1Var == v31.m) {
                                        ste steVar = obj4 instanceof ste ? (ste) obj4 : null;
                                        if (steVar != null) {
                                            steVar.a(pm1Var2, i);
                                        }
                                        t31Var.F(andIncrement);
                                        pm1Var2.i();
                                    } else if (mm1Var == v31.o) {
                                        if (andIncrement < t31Var.o()) {
                                            pm1Var2.b();
                                        }
                                    } else if (mm1Var != v31.n) {
                                        pm1Var2.b();
                                    } else {
                                        ujd.b("unexpected");
                                        mm1Var = null;
                                    }
                                }
                            }
                        }
                        mm1Var = nm1Var;
                    }
                    if (mm1Var instanceof nm1) {
                        mm1Var = null;
                    }
                    if (mm1Var != null) {
                        ((yf7) mm1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        fceVar = fceVar2;
                    } else {
                        fceVar = null;
                    }
                } while (fceVar != null);
        }
        return fceVar2;
    }
}

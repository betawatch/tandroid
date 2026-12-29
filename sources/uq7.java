// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uq7 extends y56 implements xw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uq7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        Object dl1Var;
        gl1 gl1Var;
        a8f a8fVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        a8f a8fVar2 = a8f.a;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                if (vy5.a((String) obj, ((File) serializable).getName())) {
                    vy8 vy8Var = (vy8) obj2;
                    Object d = vy8Var.d(a8fVar2);
                    if (!(d instanceof el1)) {
                        break;
                    } else {
                        Object obj3 = ((fl1) rwg.a(new xj1(vy8Var, wy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((ma3) serializable).invoke(th);
                t21 t21Var = (t21) ((zia) obj2).d;
                t21Var.c(th, false);
                do {
                    t21Var.getClass();
                    Unsafe unsafe = ny.a;
                    long longVolatile = unsafe.getLongVolatile(t21Var, t21.y);
                    long longVolatile2 = unsafe.getLongVolatile(t21Var, t21.I);
                    if (t21Var.r(longVolatile2, true)) {
                        dl1Var = new dl1(t21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        el1 el1Var = fl1.b;
                        if (longVolatile < j) {
                            Object obj4 = v21.k;
                            gl1 gl1Var2 = (gl1) unsafe.getObjectVolatile(t21Var, t21.x);
                            while (true) {
                                if (t21Var.s()) {
                                    dl1Var = new dl1(t21Var.k());
                                } else {
                                    long andIncrement = t21.c.getAndIncrement(t21Var);
                                    long j2 = v21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (gl1Var2.d != j3) {
                                        gl1 h = t21Var.h(j3, gl1Var2);
                                        if (h != null) {
                                            gl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        gl1Var = gl1Var2;
                                    }
                                    dl1Var = t21Var.C(gl1Var, i, andIncrement, obj4);
                                    gl1Var2 = gl1Var;
                                    if (dl1Var == v21.m) {
                                        npf npfVar = obj4 instanceof npf ? (npf) obj4 : null;
                                        if (npfVar != null) {
                                            npfVar.a(gl1Var2, i);
                                        }
                                        t21Var.F(andIncrement);
                                        gl1Var2.i();
                                    } else if (dl1Var == v21.o) {
                                        if (andIncrement < t21Var.o()) {
                                            gl1Var2.b();
                                        }
                                    } else if (dl1Var != v21.n) {
                                        gl1Var2.b();
                                    } else {
                                        rfe.b("unexpected");
                                        dl1Var = null;
                                    }
                                }
                            }
                        }
                        dl1Var = el1Var;
                    }
                    if (dl1Var instanceof el1) {
                        dl1Var = null;
                    }
                    if (dl1Var != null) {
                        ((ua7) dl1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        a8fVar = a8fVar2;
                    } else {
                        a8fVar = null;
                    }
                } while (a8fVar != null);
        }
        return a8fVar2;
    }
}

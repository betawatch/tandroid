// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pp7 extends x56 implements ww4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pp7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        Object cl1Var;
        fl1 fl1Var;
        j4f j4fVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        j4f j4fVar2 = j4f.a;
        uy2 uy2Var = null;
        switch (b) {
            case 0:
                if (uy5.a((String) obj, ((File) serializable).getName())) {
                    ex8 ex8Var = (ex8) obj2;
                    Object d = ex8Var.d(j4fVar2);
                    if (!(d instanceof dl1)) {
                        break;
                    } else {
                        Object obj3 = ((el1) zsg.a(new wj1(ex8Var, uy2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((la3) serializable).invoke(th);
                s21 s21Var = (s21) ((fha) obj2).d;
                s21Var.c(th, false);
                do {
                    s21Var.getClass();
                    Unsafe unsafe = ny.a;
                    long longVolatile = unsafe.getLongVolatile(s21Var, s21.y);
                    long longVolatile2 = unsafe.getLongVolatile(s21Var, s21.I);
                    if (s21Var.r(longVolatile2, true)) {
                        cl1Var = new cl1(s21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        dl1 dl1Var = el1.b;
                        if (longVolatile < j) {
                            Object obj4 = u21.k;
                            fl1 fl1Var2 = (fl1) unsafe.getObjectVolatile(s21Var, s21.x);
                            while (true) {
                                if (s21Var.s()) {
                                    cl1Var = new cl1(s21Var.k());
                                } else {
                                    long andIncrement = s21.c.getAndIncrement(s21Var);
                                    long j2 = u21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (fl1Var2.d != j3) {
                                        fl1 h = s21Var.h(j3, fl1Var2);
                                        if (h != null) {
                                            fl1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        fl1Var = fl1Var2;
                                    }
                                    cl1Var = s21Var.C(fl1Var, i, andIncrement, obj4);
                                    fl1Var2 = fl1Var;
                                    if (cl1Var == u21.m) {
                                        tlf tlfVar = obj4 instanceof tlf ? (tlf) obj4 : null;
                                        if (tlfVar != null) {
                                            tlfVar.a(fl1Var2, i);
                                        }
                                        s21Var.F(andIncrement);
                                        fl1Var2.i();
                                    } else if (cl1Var == u21.o) {
                                        if (andIncrement < s21Var.o()) {
                                            fl1Var2.b();
                                        }
                                    } else if (cl1Var != u21.n) {
                                        fl1Var2.b();
                                    } else {
                                        vce.b("unexpected");
                                        cl1Var = null;
                                    }
                                }
                            }
                        }
                        cl1Var = dl1Var;
                    }
                    if (cl1Var instanceof dl1) {
                        cl1Var = null;
                    }
                    if (cl1Var != null) {
                        ((o97) cl1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        j4fVar = j4fVar2;
                    } else {
                        j4fVar = null;
                    }
                } while (j4fVar != null);
        }
        return j4fVar2;
    }
}

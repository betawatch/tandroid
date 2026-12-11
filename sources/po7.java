// default package

import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class po7 extends p46 implements dv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ po7(Serializable serializable, Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = serializable;
        this.d = obj;
    }

    @Override // dv4
    public final Object invoke(Object obj) {
        Object wk1Var;
        zk1 zk1Var;
        mhc mhcVar;
        byte b = this.b;
        Object obj2 = this.d;
        Serializable serializable = this.c;
        mhc mhcVar2 = mhc.a;
        dz2 dz2Var = null;
        switch (b) {
            case 0:
                if (fx5.a((String) obj, ((File) serializable).getName())) {
                    kw8 kw8Var = (kw8) obj2;
                    Object d = kw8Var.d(mhcVar2);
                    if (!(d instanceof xk1)) {
                        break;
                    } else {
                        Object obj3 = ((yk1) l3e.a(new rj1(kw8Var, dz2Var, (byte) 2))).a;
                        break;
                    }
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                ((sa3) serializable).invoke(th);
                i21 i21Var = (i21) ((mga) obj2).d;
                i21Var.c(th, false);
                do {
                    i21Var.getClass();
                    Unsafe unsafe = ay.a;
                    long longVolatile = unsafe.getLongVolatile(i21Var, i21.y);
                    long longVolatile2 = unsafe.getLongVolatile(i21Var, i21.F);
                    if (i21Var.r(longVolatile2, true)) {
                        wk1Var = new wk1(i21Var.k());
                    } else {
                        long j = longVolatile2 & 1152921504606846975L;
                        xk1 xk1Var = yk1.b;
                        if (longVolatile < j) {
                            Object obj4 = k21.k;
                            zk1 zk1Var2 = (zk1) unsafe.getObjectVolatile(i21Var, i21.x);
                            while (true) {
                                if (i21Var.s()) {
                                    wk1Var = new wk1(i21Var.k());
                                } else {
                                    long andIncrement = i21.c.getAndIncrement(i21Var);
                                    long j2 = k21.b;
                                    long j3 = andIncrement / j2;
                                    int i = (int) (andIncrement % j2);
                                    if (zk1Var2.d != j3) {
                                        zk1 h = i21Var.h(j3, zk1Var2);
                                        if (h != null) {
                                            zk1Var = h;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        zk1Var = zk1Var2;
                                    }
                                    wk1Var = i21Var.C(zk1Var, i, andIncrement, obj4);
                                    zk1Var2 = zk1Var;
                                    if (wk1Var == k21.m) {
                                        ywc ywcVar = obj4 instanceof ywc ? (ywc) obj4 : null;
                                        if (ywcVar != null) {
                                            ywcVar.a(zk1Var2, i);
                                        }
                                        i21Var.F(andIncrement);
                                        zk1Var2.i();
                                    } else if (wk1Var == k21.o) {
                                        if (andIncrement < i21Var.o()) {
                                            zk1Var2.b();
                                        }
                                    } else if (wk1Var != k21.n) {
                                        zk1Var2.b();
                                    } else {
                                        xpb.d("unexpected");
                                        wk1Var = null;
                                    }
                                }
                            }
                        }
                        wk1Var = xk1Var;
                    }
                    if (wk1Var instanceof xk1) {
                        wk1Var = null;
                    }
                    if (wk1Var != null) {
                        ((r87) wk1Var).b.P(th == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th);
                        mhcVar = mhcVar2;
                    } else {
                        mhcVar = null;
                    }
                } while (mhcVar != null);
        }
        return mhcVar2;
    }
}

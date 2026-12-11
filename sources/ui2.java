// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ui2 extends x06 {
    public final gc1 e;

    public ui2(gc1 gc1Var) {
        this.e = gc1Var;
    }

    @Override // x06
    public final boolean k() {
        return true;
    }

    @Override // x06
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        h16 j = j();
        gc1 gc1Var = this.e;
        Throwable p = gc1Var.p(j);
        if (gc1Var.w()) {
            hr3 hr3Var = (hr3) gc1Var.d;
            long j2 = hr3.n;
            loop0: while (true) {
                Object objectVolatile = ay.a.getObjectVolatile(hr3Var, j2);
                qv2 qv2Var = vfc.b;
                if (fx5.a(objectVolatile, qv2Var)) {
                    do {
                        unsafe = ay.a;
                        if (unsafe.compareAndSwapObject(hr3Var, hr3.n, qv2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(hr3Var, j2) == qv2Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = ay.a;
                        if (unsafe2.compareAndSwapObject(hr3Var, hr3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(hr3Var, j2) == objectVolatile);
                }
            }
        }
        gc1Var.m(p);
        if (gc1Var.w()) {
            return;
        }
        gc1Var.n();
    }
}

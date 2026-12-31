// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eh2 extends bz5 {
    public final xb1 e;

    public eh2(xb1 xb1Var) {
        this.e = xb1Var;
    }

    @Override // bz5
    public final boolean k() {
        return true;
    }

    @Override // bz5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        lz5 j = j();
        xb1 xb1Var = this.e;
        Throwable p = xb1Var.p(j);
        if (xb1Var.w()) {
            yq3 yq3Var = (yq3) xb1Var.d;
            long j2 = yq3.n;
            loop0: while (true) {
                Object objectVolatile = jy.a.getObjectVolatile(yq3Var, j2);
                xt2 xt2Var = pef.b;
                if (lv5.a(objectVolatile, xt2Var)) {
                    do {
                        unsafe = jy.a;
                        if (unsafe.compareAndSwapObject(yq3Var, yq3.n, xt2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(yq3Var, j2) == xt2Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = jy.a;
                        if (unsafe2.compareAndSwapObject(yq3Var, yq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(yq3Var, j2) == objectVolatile);
                }
            }
        }
        xb1Var.m(p);
        if (xb1Var.w()) {
            return;
        }
        xb1Var.n();
    }
}

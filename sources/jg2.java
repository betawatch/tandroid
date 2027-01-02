// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jg2 extends zw5 {
    public final rb1 e;

    public jg2(rb1 rb1Var) {
        this.e = rb1Var;
    }

    @Override // zw5
    public final boolean k() {
        return true;
    }

    @Override // zw5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        jx5 j = j();
        rb1 rb1Var = this.e;
        Throwable p = rb1Var.p(j);
        if (rb1Var.w()) {
            pp3 pp3Var = (pp3) rb1Var.d;
            long j2 = pp3.n;
            loop0: while (true) {
                Object objectVolatile = iy.a.getObjectVolatile(pp3Var, j2);
                za4 za4Var = p18.b;
                if (mt5.a(objectVolatile, za4Var)) {
                    do {
                        unsafe = iy.a;
                        if (unsafe.compareAndSwapObject(pp3Var, pp3.n, za4Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(pp3Var, j2) == za4Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = iy.a;
                        if (unsafe2.compareAndSwapObject(pp3Var, pp3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(pp3Var, j2) == objectVolatile);
                }
            }
        }
        rb1Var.m(p);
        if (rb1Var.w()) {
            return;
        }
        rb1Var.n();
    }
}

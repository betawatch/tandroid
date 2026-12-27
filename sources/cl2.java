// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cl2 extends b86 {
    public final sd1 e;

    public cl2(sd1 sd1Var) {
        this.e = sd1Var;
    }

    @Override // b86
    public final boolean k() {
        return true;
    }

    @Override // b86
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        l86 j = j();
        sd1 sd1Var = this.e;
        Throwable p = sd1Var.p(j);
        if (sd1Var.w()) {
            nv3 nv3Var = (nv3) sd1Var.d;
            long j2 = nv3.n;
            loop0: while (true) {
                Object objectVolatile = cz.a.getObjectVolatile(nv3Var, j2);
                cy2 cy2Var = m9f.b;
                if (g46.a(objectVolatile, cy2Var)) {
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(nv3Var, nv3.n, cy2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(nv3Var, j2) == cy2Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = cz.a;
                        if (unsafe2.compareAndSwapObject(nv3Var, nv3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(nv3Var, j2) == objectVolatile);
                }
            }
        }
        sd1Var.m(p);
        if (sd1Var.w()) {
            return;
        }
        sd1Var.n();
    }
}

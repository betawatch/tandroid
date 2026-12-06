// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qi2 extends vz5 {
    public final bc1 e;

    public qi2(bc1 bc1Var) {
        this.e = bc1Var;
    }

    @Override // vz5
    public final boolean k() {
        return true;
    }

    @Override // vz5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        f06 j = j();
        bc1 bc1Var = this.e;
        Throwable p = bc1Var.p(j);
        if (bc1Var.w()) {
            fr3 fr3Var = (fr3) bc1Var.d;
            long j2 = fr3.n;
            loop0: while (true) {
                Object objectVolatile = wx.a.getObjectVolatile(fr3Var, j2);
                xu5 xu5Var = nfc.b;
                if (dw5.a(objectVolatile, xu5Var)) {
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(fr3Var, fr3.n, xu5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(fr3Var, j2) == xu5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = wx.a;
                        if (unsafe2.compareAndSwapObject(fr3Var, fr3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(fr3Var, j2) == objectVolatile);
                }
            }
        }
        bc1Var.m(p);
        if (bc1Var.w()) {
            return;
        }
        bc1Var.n();
    }
}

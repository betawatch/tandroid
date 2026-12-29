// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ps3 extends i4a {
    public static final /* synthetic */ long f = ny.a.objectFieldOffset(ps3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // i4a, w26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // i4a, w26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    k6f.c(ish.a(this.e), ggh.a(obj));
                    return;
                } else {
                    rfe.b("Already resumed");
                    return;
                }
            }
            ps3 ps3Var = this;
            if (unsafe.compareAndSwapInt(ps3Var, j, 0, 2)) {
                return;
            } else {
                this = ps3Var;
            }
        }
    }
}

// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jp3 extends sw9 {
    public static final /* synthetic */ long f = ex.a.objectFieldOffset(jp3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // sw9, tw5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // sw9, tw5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    iac.c(use.a(this.e), m0e.a(obj));
                    return;
                } else {
                    wtb.i("Already resumed");
                    return;
                }
            }
            jp3 jp3Var = this;
            if (unsafe.compareAndSwapInt(jp3Var, j, 0, 2)) {
                return;
            } else {
                this = jp3Var;
            }
        }
    }
}

// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ov3 extends gba {
    public static final /* synthetic */ long f = cz.a.objectFieldOffset(ov3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // gba, l86
    public final void f(Object obj) {
        g(obj);
    }

    @Override // gba, l86
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    m9f.a(hwg.a(this.e), xjg.a(obj));
                    return;
                } else {
                    ujd.b("Already resumed");
                    return;
                }
            }
            ov3 ov3Var = this;
            if (unsafe.compareAndSwapInt(ov3Var, j, 0, 2)) {
                return;
            } else {
                this = ov3Var;
            }
        }
    }
}

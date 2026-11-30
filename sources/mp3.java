// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mp3 extends ay9 {
    public static final /* synthetic */ long f = ex.a.objectFieldOffset(mp3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // ay9, wx5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // ay9, wx5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    pbc.c(pue.a(this.e), d3e.a(obj));
                    return;
                } else {
                    llb.g("Already resumed");
                    return;
                }
            }
            mp3 mp3Var = this;
            if (unsafe.compareAndSwapInt(mp3Var, j, 0, 2)) {
                return;
            } else {
                this = mp3Var;
            }
        }
    }
}

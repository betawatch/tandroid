// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gr3 extends l1a {
    public static final /* synthetic */ long f = wx.a.objectFieldOffset(gr3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // l1a, f06
    public final void f(Object obj) {
        g(obj);
    }

    @Override // l1a, f06
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    nfc.c(lye.a(this.e), g7e.a(obj));
                    return;
                } else {
                    fpb.c("Already resumed");
                    return;
                }
            }
            gr3 gr3Var = this;
            if (unsafe.compareAndSwapInt(gr3Var, j, 0, 2)) {
                return;
            } else {
                this = gr3Var;
            }
        }
    }
}

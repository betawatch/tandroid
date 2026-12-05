// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class br3 extends a1a {
    public static final /* synthetic */ long f = rx.a.objectFieldOffset(br3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // a1a, a06
    public final void f(Object obj) {
        g(obj);
    }

    @Override // a1a, a06
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    gfc.c(hye.a(this.e), b7e.a(obj));
                    return;
                } else {
                    xob.c("Already resumed");
                    return;
                }
            }
            br3 br3Var = this;
            if (unsafe.compareAndSwapInt(br3Var, j, 0, 2)) {
                return;
            } else {
                this = br3Var;
            }
        }
    }
}

// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class br3 extends tz9 {
    public static final /* synthetic */ long f = rx.a.objectFieldOffset(br3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // tz9, qz5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // tz9, qz5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    rdc.c(qwe.a(this.e), l5e.a(obj));
                    return;
                } else {
                    knb.g("Already resumed");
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

// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class al0 extends c2 {
    public final Thread e;
    public final g64 f;

    public al0(qy2 qy2Var, Thread thread, g64 g64Var) {
        super(qy2Var, true);
        this.e = thread;
        this.f = g64Var;
    }

    @Override // vy5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (vu5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

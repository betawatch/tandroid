// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ml0 extends c2 {
    public final Thread e;
    public final a74 f;

    public ml0(jz2 jz2Var, Thread thread, a74 a74Var) {
        super(jz2Var, true);
        this.e = thread;
        this.f = a74Var;
    }

    @Override // oz5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (ov5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

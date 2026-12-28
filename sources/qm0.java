// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qm0 extends b2 {
    public final Thread e;
    public final f84 f;

    public qm0(hz2 hz2Var, Thread thread, f84 f84Var) {
        super(hz2Var, true);
        this.e = thread;
        this.f = f84Var;
    }

    @Override // v26
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (uy5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

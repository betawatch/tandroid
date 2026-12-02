// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class al0 extends c2 {
    public final Thread e;
    public final f64 f;

    public al0(qy2 qy2Var, Thread thread, f64 f64Var) {
        super(qy2Var, true);
        this.e = thread;
        this.f = f64Var;
    }

    @Override // uy5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (uu5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

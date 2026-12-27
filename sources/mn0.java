// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mn0 extends b2 {
    public final Thread e;
    public final ub4 f;

    public mn0(c23 c23Var, Thread thread, ub4 ub4Var) {
        super(c23Var, true);
        this.e = thread;
        this.f = ub4Var;
    }

    @Override // n86
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (i46.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

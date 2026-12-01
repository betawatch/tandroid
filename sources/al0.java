// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pl0 extends c2 {
    public final Thread e;
    public final d64 f;

    public pl0(sy2 sy2Var, Thread thread, d64 d64Var) {
        super(sy2Var, true);
        this.e = thread;
        this.f = d64Var;
    }

    @Override // ox5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (pt5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

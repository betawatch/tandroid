// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mn0 extends b2 {
    public final Thread e;
    public final tb4 f;

    public mn0(b23 b23Var, Thread thread, tb4 tb4Var) {
        super(b23Var, true);
        this.e = thread;
        this.f = tb4Var;
    }

    @Override // l86
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (g46.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

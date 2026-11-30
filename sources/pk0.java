// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pk0 extends c2 {
    public final Thread e;
    public final i54 f;

    public pk0(vx2 vx2Var, Thread thread, i54 i54Var) {
        super(vx2Var, true);
        this.e = thread;
        this.f = i54Var;
    }

    @Override // tw5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (us5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

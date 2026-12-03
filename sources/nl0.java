// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nl0 extends c2 {
    public final Thread e;
    public final b74 f;

    public nl0(kz2 kz2Var, Thread thread, b74 b74Var) {
        super(kz2Var, true);
        this.e = thread;
        this.f = b74Var;
    }

    @Override // qz5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (qv5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

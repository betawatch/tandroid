// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ml0 extends c2 {
    public final Thread e;
    public final a74 f;

    public ml0(jz2 jz2Var, Thread thread, a74 a74Var) {
        super(jz2Var, true);
        this.e = thread;
        this.f = a74Var;
    }

    @Override // pz5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (pv5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pk0 extends c2 {
    public final Thread e;
    public final k54 f;

    public pk0(xx2 xx2Var, Thread thread, k54 k54Var) {
        super(xx2Var, true);
        this.e = thread;
        this.f = k54Var;
    }

    @Override // wx5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (xt5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

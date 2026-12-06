// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tl0 extends c2 {
    public final Thread e;
    public final e74 f;

    public tl0(oz2 oz2Var, Thread thread, e74 e74Var) {
        super(oz2Var, true);
        this.e = thread;
        this.f = e74Var;
    }

    @Override // f06
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (dw5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

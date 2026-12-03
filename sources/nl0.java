// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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

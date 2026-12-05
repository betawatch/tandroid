// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nl0 extends c2 {
    public final Thread e;
    public final a74 f;

    public nl0(jz2 jz2Var, Thread thread, a74 a74Var) {
        super(jz2Var, true);
        this.e = thread;
        this.f = a74Var;
    }

    @Override // a06
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (yv5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

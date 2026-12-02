// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

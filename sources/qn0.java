// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qn0 extends b2 {
    public final Thread e;
    public final bc4 f;

    public qn0(k23 k23Var, Thread thread, bc4 bc4Var) {
        super(k23Var, true);
        this.e = thread;
        this.f = bc4Var;
    }

    @Override // v86
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (q46.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pn0 extends b2 {
    public final Thread e;
    public final zb4 f;

    public pn0(i23 i23Var, Thread thread, zb4 zb4Var) {
        super(i23Var, true);
        this.e = thread;
        this.f = zb4Var;
    }

    @Override // s86
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (n46.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

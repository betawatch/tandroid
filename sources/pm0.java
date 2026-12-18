// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pm0 extends b2 {
    public final Thread e;
    public final ua4 f;

    public pm0(i13 i13Var, Thread thread, ua4 ua4Var) {
        super(i13Var, true);
        this.e = thread;
        this.f = ua4Var;
    }

    @Override // n76
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (j36.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

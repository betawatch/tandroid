// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class km0 extends b2 {
    public final Thread e;
    public final f64 f;

    public km0(ux2 ux2Var, Thread thread, f64 f64Var) {
        super(ux2Var, true);
        this.e = thread;
        this.f = f64Var;
    }

    @Override // lz5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (lv5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

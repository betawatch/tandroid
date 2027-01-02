// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hm0 extends b2 {
    public final Thread e;
    public final n44 f;

    public hm0(uw2 uw2Var, Thread thread, n44 n44Var) {
        super(uw2Var, true);
        this.e = thread;
        this.f = n44Var;
    }

    @Override // jx5
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (mt5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

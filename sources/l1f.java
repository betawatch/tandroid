// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l1f extends wr4 implements RunnableFuture {
    public volatile k1f n;

    public l1f(Callable callable) {
        this.n = new k1f(this, callable);
    }

    @Override // t2
    public final void d() {
        k1f k1fVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (k1fVar = this.n) != null) {
            bx bxVar = k1f.e;
            bx bxVar2 = k1f.d;
            Runnable runnable = (Runnable) k1fVar.get();
            if (runnable instanceof Thread) {
                ty5 ty5Var = new ty5(k1fVar);
                ty5Var.a(Thread.currentThread());
                if (k1fVar.compareAndSet(runnable, ty5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) k1fVar.getAndSet(bxVar2)) == bxVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // t2
    public final String j() {
        k1f k1fVar = this.n;
        if (k1fVar == null) {
            return super.j();
        }
        return "task=[" + k1fVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        k1f k1fVar = this.n;
        if (k1fVar != null) {
            k1fVar.run();
        }
        this.n = null;
    }
}

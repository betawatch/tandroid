// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d5f extends xr4 implements RunnableFuture {
    public volatile c5f n;

    public d5f(Callable callable) {
        this.n = new c5f(this, callable);
    }

    @Override // t2
    public final void d() {
        c5f c5fVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (c5fVar = this.n) != null) {
            bx bxVar = c5f.e;
            bx bxVar2 = c5f.d;
            Runnable runnable = (Runnable) c5fVar.get();
            if (runnable instanceof Thread) {
                uy5 uy5Var = new uy5(c5fVar);
                uy5Var.a(Thread.currentThread());
                if (c5fVar.compareAndSet(runnable, uy5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) c5fVar.getAndSet(bxVar2)) == bxVar) {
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
        c5f c5fVar = this.n;
        if (c5fVar == null) {
            return super.j();
        }
        return "task=[" + c5fVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        c5f c5fVar = this.n;
        if (c5fVar != null) {
            c5fVar.run();
        }
        this.n = null;
    }
}

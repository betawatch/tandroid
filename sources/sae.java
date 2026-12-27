// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sae extends uv4 implements RunnableFuture {
    public volatile rae n;

    public sae(Callable callable) {
        this.n = new rae(this, callable);
    }

    @Override // t2
    public final void d() {
        rae raeVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (raeVar = this.n) != null) {
            px pxVar = rae.e;
            px pxVar2 = rae.d;
            Runnable runnable = (Runnable) raeVar.get();
            if (runnable instanceof Thread) {
                h46 h46Var = new h46(raeVar);
                h46Var.a(Thread.currentThread());
                if (raeVar.compareAndSet(runnable, h46Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) raeVar.getAndSet(pxVar2)) == pxVar) {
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
        rae raeVar = this.n;
        if (raeVar == null) {
            return super.j();
        }
        return "task=[" + raeVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        rae raeVar = this.n;
        if (raeVar != null) {
            raeVar.run();
        }
        this.n = null;
    }
}

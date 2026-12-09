// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uec extends pq4 implements RunnableFuture {
    public volatile tec n;

    public uec(Callable callable) {
        this.n = new tec(this, callable);
    }

    @Override // u2
    public final void d() {
        tec tecVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (tecVar = this.n) != null) {
            pw pwVar = tec.e;
            pw pwVar2 = tec.d;
            Runnable runnable = (Runnable) tecVar.get();
            if (runnable instanceof Thread) {
                gx5 gx5Var = new gx5(tecVar);
                gx5Var.a(Thread.currentThread());
                if (tecVar.compareAndSet(runnable, gx5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) tecVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // u2
    public final String j() {
        tec tecVar = this.n;
        if (tecVar == null) {
            return super.j();
        }
        return "task=[" + tecVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        tec tecVar = this.n;
        if (tecVar != null) {
            tecVar.run();
        }
        this.n = null;
    }
}

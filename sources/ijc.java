// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ijc extends cr4 implements RunnableFuture {
    public volatile hjc n;

    public ijc(Callable callable) {
        this.n = new hjc(this, callable);
    }

    @Override // u2
    public final void d() {
        hjc hjcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (hjcVar = this.n) != null) {
            pw pwVar = hjc.e;
            pw pwVar2 = hjc.d;
            Runnable runnable = (Runnable) hjcVar.get();
            if (runnable instanceof Thread) {
                qy5 qy5Var = new qy5(hjcVar);
                qy5Var.a(Thread.currentThread());
                if (hjcVar.compareAndSet(runnable, qy5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) hjcVar.getAndSet(pwVar2)) == pwVar) {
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
        hjc hjcVar = this.n;
        if (hjcVar == null) {
            return super.j();
        }
        return "task=[" + hjcVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        hjc hjcVar = this.n;
        if (hjcVar != null) {
            hjcVar.run();
        }
        this.n = null;
    }
}

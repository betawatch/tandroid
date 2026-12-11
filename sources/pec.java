// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pec extends nq4 implements RunnableFuture {
    public volatile oec n;

    public pec(Callable callable) {
        this.n = new oec(this, callable);
    }

    @Override // u2
    public final void d() {
        oec oecVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (oecVar = this.n) != null) {
            ow owVar = oec.e;
            ow owVar2 = oec.d;
            Runnable runnable = (Runnable) oecVar.get();
            if (runnable instanceof Thread) {
                ex5 ex5Var = new ex5(oecVar);
                ex5Var.a(Thread.currentThread());
                if (oecVar.compareAndSet(runnable, ex5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) oecVar.getAndSet(owVar2)) == owVar) {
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
        oec oecVar = this.n;
        if (oecVar == null) {
            return super.j();
        }
        return "task=[" + oecVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        oec oecVar = this.n;
        if (oecVar != null) {
            oecVar.run();
        }
        this.n = null;
    }
}

// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fqc extends yv4 implements RunnableFuture {
    public volatile eqc n;

    public fqc(Callable callable) {
        this.n = new eqc(this, callable);
    }

    @Override // t2
    public final void d() {
        eqc eqcVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (eqcVar = this.n) != null) {
            rx rxVar = eqc.e;
            rx rxVar2 = eqc.d;
            Runnable runnable = (Runnable) eqcVar.get();
            if (runnable instanceof Thread) {
                m46 m46Var = new m46(eqcVar);
                m46Var.a(Thread.currentThread());
                if (eqcVar.compareAndSet(runnable, m46Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) eqcVar.getAndSet(rxVar2)) == rxVar) {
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
        eqc eqcVar = this.n;
        if (eqcVar == null) {
            return super.j();
        }
        return "task=[" + eqcVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        eqc eqcVar = this.n;
        if (eqcVar != null) {
            eqcVar.run();
        }
        this.n = null;
    }
}

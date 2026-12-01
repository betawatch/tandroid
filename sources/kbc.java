// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kbc extends fp4 implements RunnableFuture {
    public volatile jbc n;

    public kbc(Callable callable) {
        this.n = new jbc(this, callable);
    }

    @Override // u2
    public final void d() {
        jbc jbcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (jbcVar = this.n) != null) {
            rv rvVar = jbc.e;
            rv rvVar2 = jbc.d;
            Runnable runnable = (Runnable) jbcVar.get();
            if (runnable instanceof Thread) {
                uu5 uu5Var = new uu5(jbcVar);
                uu5Var.a(Thread.currentThread());
                if (jbcVar.compareAndSet(runnable, uu5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) jbcVar.getAndSet(rvVar2)) == rvVar) {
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
        jbc jbcVar = this.n;
        if (jbcVar == null) {
            return super.j();
        }
        return "task=[" + jbcVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        jbc jbcVar = this.n;
        if (jbcVar != null) {
            jbcVar.run();
        }
        this.n = null;
    }
}

// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class nbc extends ep4 implements RunnableFuture {
    public volatile mbc n;

    public nbc(Callable callable) {
        this.n = new mbc(this, callable);
    }

    @Override // u2
    public final void d() {
        mbc mbcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (mbcVar = this.n) != null) {
            rv rvVar = mbc.e;
            rv rvVar2 = mbc.d;
            Runnable runnable = (Runnable) mbcVar.get();
            if (runnable instanceof Thread) {
                tu5 tu5Var = new tu5(mbcVar);
                tu5Var.a(Thread.currentThread());
                if (mbcVar.compareAndSet(runnable, tu5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) mbcVar.getAndSet(rvVar2)) == rvVar) {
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
        mbc mbcVar = this.n;
        if (mbcVar == null) {
            return super.j();
        }
        return "task=[" + mbcVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        mbc mbcVar = this.n;
        if (mbcVar != null) {
            mbcVar.run();
        }
        this.n = null;
    }
}

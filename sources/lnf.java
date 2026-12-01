// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lnf extends cmf implements RunnableFuture {
    public volatile jbc n;

    public lnf(Callable callable) {
        this.n = new jbc(this, callable);
    }

    @Override // cmf
    public final String a() {
        jbc jbcVar = this.n;
        return jbcVar != null ? sw6.o("task=[", jbcVar.toString(), "]") : super.a();
    }

    @Override // cmf
    public final void d() {
        jbc jbcVar;
        Object obj = this.a;
        if ((obj instanceof ulf) && ((ulf) obj).a && (jbcVar = this.n) != null) {
            rv rvVar = jbc.h;
            rv rvVar2 = jbc.f;
            Runnable runnable = (Runnable) jbcVar.get();
            if (runnable instanceof Thread) {
                qmf qmfVar = new qmf(jbcVar);
                qmfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (jbcVar.compareAndSet(runnable, qmfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) jbcVar.getAndSet(rvVar2)) == rvVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) jbcVar.getAndSet(rvVar2)) == rvVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.n = null;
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

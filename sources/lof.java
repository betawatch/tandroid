// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lof extends cnf implements RunnableFuture {
    public volatile ecc n;

    public lof(Callable callable) {
        this.n = new ecc(this, callable);
    }

    @Override // cnf
    public final String a() {
        ecc eccVar = this.n;
        return eccVar != null ? ig4.y("task=[", eccVar.toString(), "]") : super.a();
    }

    @Override // cnf
    public final void d() {
        ecc eccVar;
        Object obj = this.a;
        if ((obj instanceof umf) && ((umf) obj).a && (eccVar = this.n) != null) {
            ew ewVar = ecc.h;
            ew ewVar2 = ecc.f;
            Runnable runnable = (Runnable) eccVar.get();
            if (runnable instanceof Thread) {
                qnf qnfVar = new qnf(eccVar);
                qnfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (eccVar.compareAndSet(runnable, qnfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) eccVar.getAndSet(ewVar2)) == ewVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) eccVar.getAndSet(ewVar2)) == ewVar) {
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
        ecc eccVar = this.n;
        if (eccVar != null) {
            eccVar.run();
        }
        this.n = null;
    }
}

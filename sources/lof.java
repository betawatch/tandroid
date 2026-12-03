// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lof extends cnf implements RunnableFuture {
    public volatile fcc n;

    public lof(Callable callable) {
        this.n = new fcc(this, callable);
    }

    @Override // cnf
    public final String a() {
        fcc fccVar = this.n;
        return fccVar != null ? en4.x("task=[", fccVar.toString(), "]") : super.a();
    }

    @Override // cnf
    public final void d() {
        fcc fccVar;
        Object obj = this.a;
        if ((obj instanceof umf) && ((umf) obj).a && (fccVar = this.n) != null) {
            fw fwVar = fcc.h;
            fw fwVar2 = fcc.f;
            Runnable runnable = (Runnable) fccVar.get();
            if (runnable instanceof Thread) {
                qnf qnfVar = new qnf(fccVar);
                qnfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (fccVar.compareAndSet(runnable, qnfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) fccVar.getAndSet(fwVar2)) == fwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) fccVar.getAndSet(fwVar2)) == fwVar) {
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
        fcc fccVar = this.n;
        if (fccVar != null) {
            fccVar.run();
        }
        this.n = null;
    }
}

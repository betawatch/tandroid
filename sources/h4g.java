// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h4g extends y2g implements RunnableFuture {
    public volatile eqc n;

    public h4g(Callable callable) {
        this.n = new eqc(this, callable);
    }

    @Override // y2g
    public final String a() {
        eqc eqcVar = this.n;
        return eqcVar != null ? jz6.n("task=[", eqcVar.toString(), "]") : super.a();
    }

    @Override // y2g
    public final void d() {
        eqc eqcVar;
        Object obj = this.a;
        if ((obj instanceof q2g) && ((q2g) obj).a && (eqcVar = this.n) != null) {
            rx rxVar = eqc.h;
            rx rxVar2 = eqc.f;
            Runnable runnable = (Runnable) eqcVar.get();
            if (runnable instanceof Thread) {
                m3g m3gVar = new m3g(eqcVar);
                m3gVar.setExclusiveOwnerThread(Thread.currentThread());
                if (eqcVar.compareAndSet(runnable, m3gVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) eqcVar.getAndSet(rxVar2)) == rxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) eqcVar.getAndSet(rxVar2)) == rxVar) {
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
        eqc eqcVar = this.n;
        if (eqcVar != null) {
            eqcVar.run();
        }
        this.n = null;
    }
}

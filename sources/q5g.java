// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q5g extends h4g implements RunnableFuture {
    public volatile nrc n;

    public q5g(Callable callable) {
        this.n = new nrc(this, callable);
    }

    @Override // h4g
    public final String a() {
        nrc nrcVar = this.n;
        return nrcVar != null ? yz6.m("task=[", nrcVar.toString(), "]") : super.a();
    }

    @Override // h4g
    public final void d() {
        nrc nrcVar;
        Object obj = this.a;
        if ((obj instanceof z3g) && ((z3g) obj).a && (nrcVar = this.n) != null) {
            rx rxVar = nrc.h;
            rx rxVar2 = nrc.f;
            Runnable runnable = (Runnable) nrcVar.get();
            if (runnable instanceof Thread) {
                v4g v4gVar = new v4g(nrcVar);
                v4gVar.setExclusiveOwnerThread(Thread.currentThread());
                if (nrcVar.compareAndSet(runnable, v4gVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) nrcVar.getAndSet(rxVar2)) == rxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) nrcVar.getAndSet(rxVar2)) == rxVar) {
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
        nrc nrcVar = this.n;
        if (nrcVar != null) {
            nrcVar.run();
        }
        this.n = null;
    }
}

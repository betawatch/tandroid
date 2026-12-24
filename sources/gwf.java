// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gwf extends xuf implements RunnableFuture {
    public volatile hjc n;

    public gwf(Callable callable) {
        this.n = new hjc(this, callable);
    }

    @Override // xuf
    public final String a() {
        hjc hjcVar = this.n;
        return hjcVar != null ? ho4.x("task=[", hjcVar.toString(), "]") : super.a();
    }

    @Override // xuf
    public final void d() {
        hjc hjcVar;
        Object obj = this.a;
        if ((obj instanceof puf) && ((puf) obj).a && (hjcVar = this.n) != null) {
            pw pwVar = hjc.h;
            pw pwVar2 = hjc.f;
            Runnable runnable = (Runnable) hjcVar.get();
            if (runnable instanceof Thread) {
                lvf lvfVar = new lvf(hjcVar);
                lvfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (hjcVar.compareAndSet(runnable, lvfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) hjcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) hjcVar.getAndSet(pwVar2)) == pwVar) {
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
        hjc hjcVar = this.n;
        if (hjcVar != null) {
            hjcVar.run();
        }
        this.n = null;
    }
}

// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dlf extends ujf implements RunnableFuture {
    public volatile i9c n;

    public dlf(Callable callable) {
        this.n = new i9c(this, callable);
    }

    @Override // ujf
    public final String a() {
        i9c i9cVar = this.n;
        return i9cVar != null ? te4.y("task=[", i9cVar.toString(), "]") : super.a();
    }

    @Override // ujf
    public final void d() {
        i9c i9cVar;
        Object obj = this.a;
        if ((obj instanceof mjf) && ((mjf) obj).a && (i9cVar = this.n) != null) {
            sw swVar = i9c.h;
            sw swVar2 = i9c.f;
            Runnable runnable = (Runnable) i9cVar.get();
            if (runnable instanceof Thread) {
                ikf ikfVar = new ikf(i9cVar);
                ikfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (i9cVar.compareAndSet(runnable, ikfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) i9cVar.getAndSet(swVar2)) == swVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) i9cVar.getAndSet(swVar2)) == swVar) {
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
        i9c i9cVar = this.n;
        if (i9cVar != null) {
            i9cVar.run();
        }
        this.n = null;
    }
}

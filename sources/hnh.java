// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hnh extends ylh implements RunnableFuture {
    public volatile f9e n;

    public hnh(Callable callable) {
        this.n = new f9e(this, callable);
    }

    @Override // ylh
    public final String a() {
        f9e f9eVar = this.n;
        return f9eVar != null ? cz6.n("task=[", f9eVar.toString(), "]") : super.a();
    }

    @Override // ylh
    public final void d() {
        f9e f9eVar;
        Object obj = this.a;
        if ((obj instanceof qlh) && ((qlh) obj).a && (f9eVar = this.n) != null) {
            px pxVar = f9e.h;
            px pxVar2 = f9e.f;
            Runnable runnable = (Runnable) f9eVar.get();
            if (runnable instanceof Thread) {
                mmh mmhVar = new mmh(f9eVar);
                mmhVar.setExclusiveOwnerThread(Thread.currentThread());
                if (f9eVar.compareAndSet(runnable, mmhVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) f9eVar.getAndSet(pxVar2)) == pxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) f9eVar.getAndSet(pxVar2)) == pxVar) {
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
        f9e f9eVar = this.n;
        if (f9eVar != null) {
            f9eVar.run();
        }
        this.n = null;
    }
}

// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mof extends dnf implements RunnableFuture {
    public volatile fcc n;

    public mof(Callable callable) {
        this.n = new fcc(this, callable);
    }

    @Override // dnf
    public final String a() {
        fcc fccVar = this.n;
        return fccVar != null ? jg4.y("task=[", fccVar.toString(), "]") : super.a();
    }

    @Override // dnf
    public final void d() {
        fcc fccVar;
        Object obj = this.a;
        if ((obj instanceof vmf) && ((vmf) obj).a && (fccVar = this.n) != null) {
            ew ewVar = fcc.h;
            ew ewVar2 = fcc.f;
            Runnable runnable = (Runnable) fccVar.get();
            if (runnable instanceof Thread) {
                rnf rnfVar = new rnf(fccVar);
                rnfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (fccVar.compareAndSet(runnable, rnfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) fccVar.getAndSet(ewVar2)) == ewVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) fccVar.getAndSet(ewVar2)) == ewVar) {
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

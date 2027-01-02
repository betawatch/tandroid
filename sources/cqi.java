// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cqi extends toi implements RunnableFuture {
    public volatile hdf n;

    public cqi(Callable callable) {
        this.n = new hdf(this, callable);
    }

    @Override // toi
    public final String a() {
        hdf hdfVar = this.n;
        return hdfVar != null ? tm6.p("task=[", hdfVar.toString(), "]") : super.a();
    }

    @Override // toi
    public final void d() {
        hdf hdfVar;
        Object obj = this.a;
        if ((obj instanceof loi) && ((loi) obj).a && (hdfVar = this.n) != null) {
            yw ywVar = hdf.h;
            yw ywVar2 = hdf.f;
            Runnable runnable = (Runnable) hdfVar.get();
            if (runnable instanceof Thread) {
                hpi hpiVar = new hpi(hdfVar);
                hpiVar.setExclusiveOwnerThread(Thread.currentThread());
                if (hdfVar.compareAndSet(runnable, hpiVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) hdfVar.getAndSet(ywVar2)) == ywVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) hdfVar.getAndSet(ywVar2)) == ywVar) {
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
        hdf hdfVar = this.n;
        if (hdfVar != null) {
            hdfVar.run();
        }
        this.n = null;
    }
}

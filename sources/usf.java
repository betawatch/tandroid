// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class usf extends lrf implements RunnableFuture {
    public volatile ogc n;

    public usf(Callable callable) {
        this.n = new ogc(this, callable);
    }

    @Override // lrf
    public final String a() {
        ogc ogcVar = this.n;
        return ogcVar != null ? io4.x("task=[", ogcVar.toString(), "]") : super.a();
    }

    @Override // lrf
    public final void d() {
        ogc ogcVar;
        Object obj = this.a;
        if ((obj instanceof drf) && ((drf) obj).a && (ogcVar = this.n) != null) {
            pw pwVar = ogc.h;
            pw pwVar2 = ogc.f;
            Runnable runnable = (Runnable) ogcVar.get();
            if (runnable instanceof Thread) {
                zrf zrfVar = new zrf(ogcVar);
                zrfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (ogcVar.compareAndSet(runnable, zrfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) ogcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) ogcVar.getAndSet(pwVar2)) == pwVar) {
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
        ogc ogcVar = this.n;
        if (ogcVar != null) {
            ogcVar.run();
        }
        this.n = null;
    }
}

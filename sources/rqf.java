// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rqf extends ipf implements RunnableFuture {
    public volatile oec n;

    public rqf(Callable callable) {
        this.n = new oec(this, callable);
    }

    @Override // ipf
    public final String a() {
        oec oecVar = this.n;
        return oecVar != null ? ah4.y("task=[", oecVar.toString(), "]") : super.a();
    }

    @Override // ipf
    public final void d() {
        oec oecVar;
        Object obj = this.a;
        if ((obj instanceof apf) && ((apf) obj).a && (oecVar = this.n) != null) {
            ow owVar = oec.h;
            ow owVar2 = oec.f;
            Runnable runnable = (Runnable) oecVar.get();
            if (runnable instanceof Thread) {
                wpf wpfVar = new wpf(oecVar);
                wpfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (oecVar.compareAndSet(runnable, wpfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) oecVar.getAndSet(owVar2)) == owVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) oecVar.getAndSet(owVar2)) == owVar) {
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
        oec oecVar = this.n;
        if (oecVar != null) {
            oecVar.run();
        }
        this.n = null;
    }
}

// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gqf extends xof implements RunnableFuture {
    public volatile zdc n;

    public gqf(Callable callable) {
        this.n = new zdc(this, callable);
    }

    @Override // xof
    public final String a() {
        zdc zdcVar = this.n;
        return zdcVar != null ? xg4.y("task=[", zdcVar.toString(), "]") : super.a();
    }

    @Override // xof
    public final void d() {
        zdc zdcVar;
        Object obj = this.a;
        if ((obj instanceof pof) && ((pof) obj).a && (zdcVar = this.n) != null) {
            kw kwVar = zdc.h;
            kw kwVar2 = zdc.f;
            Runnable runnable = (Runnable) zdcVar.get();
            if (runnable instanceof Thread) {
                lpf lpfVar = new lpf(zdcVar);
                lpfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (zdcVar.compareAndSet(runnable, lpfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) zdcVar.getAndSet(kwVar2)) == kwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) zdcVar.getAndSet(kwVar2)) == kwVar) {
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
        zdc zdcVar = this.n;
        if (zdcVar != null) {
            zdcVar.run();
        }
        this.n = null;
    }
}

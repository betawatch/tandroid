// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class mnf extends dmf implements RunnableFuture {
    public volatile mbc n;

    public mnf(Callable callable) {
        this.n = new mbc(this, callable);
    }

    @Override // dmf
    public final String a() {
        mbc mbcVar = this.n;
        return mbcVar != null ? rw6.o("task=[", mbcVar.toString(), "]") : super.a();
    }

    @Override // dmf
    public final void d() {
        mbc mbcVar;
        Object obj = this.a;
        if ((obj instanceof vlf) && ((vlf) obj).a && (mbcVar = this.n) != null) {
            rv rvVar = mbc.h;
            rv rvVar2 = mbc.f;
            Runnable runnable = (Runnable) mbcVar.get();
            if (runnable instanceof Thread) {
                rmf rmfVar = new rmf(mbcVar);
                rmfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (mbcVar.compareAndSet(runnable, rmfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) mbcVar.getAndSet(rvVar2)) == rvVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) mbcVar.getAndSet(rvVar2)) == rvVar) {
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
        mbc mbcVar = this.n;
        if (mbcVar != null) {
            mbcVar.run();
        }
        this.n = null;
    }
}

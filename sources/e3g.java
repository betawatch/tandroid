// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e3g extends v1g implements RunnableFuture {
    public volatile ipc n;

    public e3g(Callable callable) {
        this.n = new ipc(this, callable);
    }

    @Override // v1g
    public final String a() {
        ipc ipcVar = this.n;
        return ipcVar != null ? ny6.m("task=[", ipcVar.toString(), "]") : super.a();
    }

    @Override // v1g
    public final void d() {
        ipc ipcVar;
        Object obj = this.a;
        if ((obj instanceof n1g) && ((n1g) obj).a && (ipcVar = this.n) != null) {
            rw rwVar = ipc.h;
            rw rwVar2 = ipc.f;
            Runnable runnable = (Runnable) ipcVar.get();
            if (runnable instanceof Thread) {
                j2g j2gVar = new j2g(ipcVar);
                j2gVar.setExclusiveOwnerThread(Thread.currentThread());
                if (ipcVar.compareAndSet(runnable, j2gVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) ipcVar.getAndSet(rwVar2)) == rwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) ipcVar.getAndSet(rwVar2)) == rwVar) {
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
        ipc ipcVar = this.n;
        if (ipcVar != null) {
            ipcVar.run();
        }
        this.n = null;
    }
}

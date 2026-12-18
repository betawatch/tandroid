// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jpc extends wu4 implements RunnableFuture {
    public volatile ipc n;

    public jpc(Callable callable) {
        this.n = new ipc(this, callable);
    }

    @Override // t2
    public final void d() {
        ipc ipcVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (ipcVar = this.n) != null) {
            rw rwVar = ipc.e;
            rw rwVar2 = ipc.d;
            Runnable runnable = (Runnable) ipcVar.get();
            if (runnable instanceof Thread) {
                i36 i36Var = new i36(ipcVar);
                i36Var.a(Thread.currentThread());
                if (ipcVar.compareAndSet(runnable, i36Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) ipcVar.getAndSet(rwVar2)) == rwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // t2
    public final String j() {
        ipc ipcVar = this.n;
        if (ipcVar == null) {
            return super.j();
        }
        return "task=[" + ipcVar + "]";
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

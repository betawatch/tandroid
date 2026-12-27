// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g9e extends tv4 implements RunnableFuture {
    public volatile f9e n;

    public g9e(Callable callable) {
        this.n = new f9e(this, callable);
    }

    @Override // t2
    public final void d() {
        f9e f9eVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (f9eVar = this.n) != null) {
            px pxVar = f9e.e;
            px pxVar2 = f9e.d;
            Runnable runnable = (Runnable) f9eVar.get();
            if (runnable instanceof Thread) {
                f46 f46Var = new f46(f9eVar);
                f46Var.a(Thread.currentThread());
                if (f9eVar.compareAndSet(runnable, f46Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) f9eVar.getAndSet(pxVar2)) == pxVar) {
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
        f9e f9eVar = this.n;
        if (f9eVar == null) {
            return super.j();
        }
        return "task=[" + f9eVar + "]";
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

// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pgc extends cr4 implements RunnableFuture {
    public volatile ogc n;

    public pgc(Callable callable) {
        this.n = new ogc(this, callable);
    }

    @Override // u2
    public final void d() {
        ogc ogcVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (ogcVar = this.n) != null) {
            pw pwVar = ogc.e;
            pw pwVar2 = ogc.d;
            Runnable runnable = (Runnable) ogcVar.get();
            if (runnable instanceof Thread) {
                cy5 cy5Var = new cy5(ogcVar);
                cy5Var.a(Thread.currentThread());
                if (ogcVar.compareAndSet(runnable, cy5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) ogcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // u2
    public final String j() {
        ogc ogcVar = this.n;
        if (ogcVar == null) {
            return super.j();
        }
        return "task=[" + ogcVar + "]";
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

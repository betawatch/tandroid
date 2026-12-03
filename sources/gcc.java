// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gcc extends yp4 implements RunnableFuture {
    public volatile fcc n;

    public gcc(Callable callable) {
        this.n = new fcc(this, callable);
    }

    @Override // u2
    public final void d() {
        fcc fccVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (fccVar = this.n) != null) {
            ew ewVar = fcc.e;
            ew ewVar2 = fcc.d;
            Runnable runnable = (Runnable) fccVar.get();
            if (runnable instanceof Thread) {
                ov5 ov5Var = new ov5(fccVar);
                ov5Var.a(Thread.currentThread());
                if (fccVar.compareAndSet(runnable, ov5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) fccVar.getAndSet(ewVar2)) == ewVar) {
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
        fcc fccVar = this.n;
        if (fccVar == null) {
            return super.j();
        }
        return "task=[" + fccVar + "]";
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

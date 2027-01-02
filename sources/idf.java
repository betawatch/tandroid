// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class idf extends rn4 implements RunnableFuture {
    public volatile hdf n;

    public idf(Callable callable) {
        this.n = new hdf(this, callable);
    }

    @Override // o2
    public final void f() {
        hdf hdfVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (hdfVar = this.n) != null) {
            yw ywVar = hdf.e;
            yw ywVar2 = hdf.d;
            Runnable runnable = (Runnable) hdfVar.get();
            if (runnable instanceof Thread) {
                lt5 lt5Var = new lt5(hdfVar);
                lt5Var.a(Thread.currentThread());
                if (hdfVar.compareAndSet(runnable, lt5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) hdfVar.getAndSet(ywVar2)) == ywVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // o2
    public final String l() {
        hdf hdfVar = this.n;
        if (hdfVar == null) {
            return super.l();
        }
        return "task=[" + hdfVar + "]";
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

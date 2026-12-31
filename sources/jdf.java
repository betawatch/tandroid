// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jdf extends lp4 implements RunnableFuture {
    public volatile idf n;

    public jdf(Callable callable) {
        this.n = new idf(this, callable);
    }

    @Override // o2
    public final void f() {
        idf idfVar;
        Object obj = this.a;
        if ((obj instanceof h2) && ((h2) obj).a && (idfVar = this.n) != null) {
            yw ywVar = idf.e;
            yw ywVar2 = idf.d;
            Runnable runnable = (Runnable) idfVar.get();
            if (runnable instanceof Thread) {
                kv5 kv5Var = new kv5(idfVar);
                kv5Var.a(Thread.currentThread());
                if (idfVar.compareAndSet(runnable, kv5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) idfVar.getAndSet(ywVar2)) == ywVar) {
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
        idf idfVar = this.n;
        if (idfVar == null) {
            return super.l();
        }
        return "task=[" + idfVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        idf idfVar = this.n;
        if (idfVar != null) {
            idfVar.run();
        }
        this.n = null;
    }
}

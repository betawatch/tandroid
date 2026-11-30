// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jmf extends alf implements RunnableFuture {
    public volatile eac n;

    public jmf(Callable callable) {
        this.n = new eac(this, callable);
    }

    @Override // alf
    public final String a() {
        eac eacVar = this.n;
        return eacVar != null ? uv6.o("task=[", eacVar.toString(), "]") : super.a();
    }

    @Override // alf
    public final void d() {
        eac eacVar;
        Object obj = this.a;
        if ((obj instanceof skf) && ((skf) obj).a && (eacVar = this.n) != null) {
            sv svVar = eac.h;
            sv svVar2 = eac.f;
            Runnable runnable = (Runnable) eacVar.get();
            if (runnable instanceof Thread) {
                olf olfVar = new olf(eacVar);
                olfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (eacVar.compareAndSet(runnable, olfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) eacVar.getAndSet(svVar2)) == svVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) eacVar.getAndSet(svVar2)) == svVar) {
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
        eac eacVar = this.n;
        if (eacVar != null) {
            eacVar.run();
        }
        this.n = null;
    }
}

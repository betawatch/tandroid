// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class efi extends vdi implements RunnableFuture {
    public volatile k1f n;

    public efi(Callable callable) {
        this.n = new k1f(this, callable);
    }

    @Override // vdi
    public final String a() {
        k1f k1fVar = this.n;
        return k1fVar != null ? ss6.o("task=[", k1fVar.toString(), "]") : super.a();
    }

    @Override // vdi
    public final void d() {
        k1f k1fVar;
        Object obj = this.a;
        if ((obj instanceof ndi) && ((ndi) obj).a && (k1fVar = this.n) != null) {
            bx bxVar = k1f.h;
            bx bxVar2 = k1f.f;
            Runnable runnable = (Runnable) k1fVar.get();
            if (runnable instanceof Thread) {
                jei jeiVar = new jei(k1fVar);
                jeiVar.setExclusiveOwnerThread(Thread.currentThread());
                if (k1fVar.compareAndSet(runnable, jeiVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) k1fVar.getAndSet(bxVar2)) == bxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) k1fVar.getAndSet(bxVar2)) == bxVar) {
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
        k1f k1fVar = this.n;
        if (k1fVar != null) {
            k1fVar.run();
        }
        this.n = null;
    }
}

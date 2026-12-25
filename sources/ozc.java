// default package

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ozc {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final mzc d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    /* JADX WARN: Type inference failed for: r0v3, types: [int, short] */
    static {
        h = (int) (swc.S() ? 5000L : 500L);
    }

    public ozc(ExecutorService executorService, boolean z, mzc mzcVar) {
        this.b = executorService;
        this.c = executorService.submit(new kzc());
        this.a = z;
        this.d = mzcVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean z = false;
        this.b.submit(new wqc((Object) this, z, (Object) new ih1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(jzc.a(exc, -9223372036854775807L));
        }
    }

    public final void c(nzc nzcVar) {
        if (d()) {
            try {
                nzcVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new yvc(this, nzcVar, (byte) 10)).get(h, TimeUnit.MILLISECONDS);
        } catch (RuntimeException | ExecutionException | TimeoutException e2) {
            b(e2);
        }
    }

    public final boolean d() {
        try {
            return Thread.currentThread() == ((Thread) this.c.get((long) h, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e2) {
            b(e2);
            return false;
        }
    }

    public final void e(nzc nzcVar) {
        tjf.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new wqc((Object) this, false, (Object) nzcVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.c(new jzc("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(nzc nzcVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new wqc((Object) this, z, (Object) nzcVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(nzc nzcVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(nzcVar);
            f(new lzc(), true);
        }
    }

    public final void h() {
        try {
            tjf.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}

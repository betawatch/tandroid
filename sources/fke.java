// default package

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fke {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final dke d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    /* JADX WARN: Type inference failed for: r0v3, types: [int, short] */
    static {
        h = (int) (ghe.S() ? 5000L : 500L);
    }

    public fke(ExecutorService executorService, boolean z, dke dkeVar) {
        this.b = executorService;
        this.c = executorService.submit(new bke());
        this.a = z;
        this.d = dkeVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean z = false;
        this.b.submit(new jbe((Object) this, z, (Object) new eh1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(ake.a(exc, -9223372036854775807L));
        }
    }

    public final void c(eke ekeVar) {
        if (d()) {
            try {
                ekeVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new mge(this, ekeVar, (byte) 12)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(eke ekeVar) {
        i4h.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new jbe((Object) this, false, (Object) ekeVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.c(new ake("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(eke ekeVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new jbe((Object) this, z, (Object) ekeVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(eke ekeVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(ekeVar);
            f(new cke(), true);
        }
    }

    public final void h() {
        try {
            i4h.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}

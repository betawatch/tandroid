// default package

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a1d {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final y0d d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    /* JADX WARN: Type inference failed for: r0v3, types: [int, short] */
    static {
        h = (int) (ayc.S() ? 5000L : 500L);
    }

    public a1d(ExecutorService executorService, boolean z, y0d y0dVar) {
        this.b = executorService;
        this.c = executorService.submit(new w0d());
        this.a = z;
        this.d = y0dVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean z = false;
        this.b.submit(new fsc((Object) this, z, (Object) new kh1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(v0d.a(exc, -9223372036854775807L));
        }
    }

    public final void c(z0d z0dVar) {
        if (d()) {
            try {
                z0dVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new fxc(this, z0dVar, (byte) 13)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(z0d z0dVar) {
        alf.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new fsc((Object) this, false, (Object) z0dVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.c(new v0d("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(z0d z0dVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new fsc((Object) this, z, (Object) z0dVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(z0d z0dVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(z0dVar);
            f(new x0d(), true);
        }
    }

    public final void h() {
        try {
            alf.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}

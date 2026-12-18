// default package

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pyc {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final nyc d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    /* JADX WARN: Type inference failed for: r0v3, types: [int, short] */
    static {
        h = (int) (ovc.S() ? 5000L : 500L);
    }

    public pyc(ExecutorService executorService, boolean z, nyc nycVar) {
        this.b = executorService;
        this.c = executorService.submit(new lyc());
        this.a = z;
        this.d = nycVar;
    }

    public final void a() {
        byte b;
        synchronized (this.e) {
            b = 1;
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.b.submit(new txc((Object) this, false, (Object) new mg1(this, countDownLatch, (byte) 6), b));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(kyc.a(exc, -9223372036854775807L));
        }
    }

    public final void c(oyc oycVar) {
        if (d()) {
            try {
                oycVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new gyc(this, oycVar, (byte) 1)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(oyc oycVar) {
        byte b = 1;
        nif.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new txc((Object) this, false, (Object) oycVar, b));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.c(new kyc("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(oyc oycVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new txc((Object) this, z, (Object) oycVar, (byte) 1));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(oyc oycVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(oycVar);
            f(new myc(), true);
        }
    }

    public final void h() {
        try {
            nif.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}

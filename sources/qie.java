// default package

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qie {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final oie d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    /* JADX WARN: Type inference failed for: r0v3, types: [int, short] */
    static {
        h = (int) (ufe.S() ? 5000L : 500L);
    }

    public qie(ExecutorService executorService, boolean z, oie oieVar) {
        this.b = executorService;
        this.c = executorService.submit(new mie());
        this.a = z;
        this.d = oieVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean z = false;
        this.b.submit(new x9e((Object) this, z, (Object) new dh1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.c(lie.a(exc, -9223372036854775807L));
        }
    }

    public final void c(pie pieVar) {
        if (d()) {
            try {
                pieVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new hfe((Object) this, (Object) pieVar, (byte) 9)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(pie pieVar) {
        v2h.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new x9e((Object) this, false, (Object) pieVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.c(new lie("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(pie pieVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new x9e((Object) this, z, (Object) pieVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(pie pieVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(pieVar);
            f(new nie(), true);
        }
    }

    public final void h() {
        try {
            v2h.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}

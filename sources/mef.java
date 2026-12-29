// default package

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mef {
    public static final short h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final kef d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    /* JADX WARN: Type inference failed for: r0v3, types: [int, short] */
    static {
        h = (int) (lbf.S() ? 5000L : 500L);
    }

    public mef(ExecutorService executorService, boolean z, kef kefVar) {
        this.b = executorService;
        this.c = executorService.submit(new ief());
        this.a = z;
        this.d = kefVar;
    }

    public final void a() {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean z = false;
        this.b.submit(new u5f((Object) this, z, (Object) new wf1(this, countDownLatch, (byte) 6), (byte) 2));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.d.d(hef.a(exc, -9223372036854775807L));
        }
    }

    public final void c(lef lefVar) {
        if (d()) {
            try {
                lefVar.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new jaf(this, lefVar, (byte) 15)).get(h, TimeUnit.MILLISECONDS);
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

    public final void e(lef lefVar) {
        wyh.q(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new u5f((Object) this, false, (Object) lefVar, (byte) 2));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.d(new hef("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(lef lefVar, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new u5f((Object) this, z, (Object) lefVar, (byte) 2));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(lef lefVar) {
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.f.add(lefVar);
            f(new jef(), true);
        }
    }

    public final void h() {
        try {
            wyh.q(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}

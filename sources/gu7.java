// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class gu7 implements Closeable, eg6 {
    public static final j5 e = new j5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final wv6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public gu7(wv6 wv6Var, Executor executor) {
        this.b = wv6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) wv6Var.b).incrementAndGet();
        wv6Var.a(executor, mnf.a, cancellationTokenSource.getToken()).addOnFailureListener(wph.f);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @j88(vf6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(p26 p26Var) {
        if (this.a.get()) {
            return Tasks.forException(new cu7("This detector is already closed!", 14));
        }
        if (p26Var.b < 32 || p26Var.c < 32) {
            return Tasks.forException(new cu7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new x2b(this, p26Var), this.c.getToken());
    }
}

// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class st7 implements Closeable, cg6 {
    public static final j5 e = new j5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final uv6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public st7(uv6 uv6Var, Executor executor) {
        this.b = uv6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) uv6Var.b).incrementAndGet();
        uv6Var.a(executor, xlf.a, cancellationTokenSource.getToken()).addOnFailureListener(hoh.f);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @m78(tf6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(n26 n26Var) {
        if (this.a.get()) {
            return Tasks.forException(new ot7("This detector is already closed!", 14));
        }
        if (n26Var.b < 32 || n26Var.c < 32) {
            return Tasks.forException(new ot7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new y1b(this, n26Var), this.c.getToken());
    }
}

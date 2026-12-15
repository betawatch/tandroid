// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class hn7 implements Closeable, z96 {
    public static final s33 e = new s33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final np6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public hn7(np6 np6Var, Executor executor) {
        this.b = np6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) np6Var.b).incrementAndGet();
        np6Var.a(executor, krd.a, cancellationTokenSource.getToken()).addOnFailureListener(cif.f);
    }

    public final synchronized Task c(vw5 vw5Var) {
        if (this.a.get()) {
            return Tasks.forException(new dn7("This detector is already closed!", 14));
        }
        if (vw5Var.b < 32 || vw5Var.c < 32) {
            return Tasks.forException(new dn7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new yta(this, vw5Var), this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @p08(q96.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}

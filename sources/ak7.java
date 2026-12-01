// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ak7 implements Closeable, k66 {
    public static final d23 e = new d23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final xl6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ak7(xl6 xl6Var, Executor executor) {
        this.b = xl6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        xl6Var.b.incrementAndGet();
        xl6Var.a(executor, xld.a, cancellationTokenSource.getToken()).addOnFailureListener(qcf.f);
    }

    public final synchronized Task c(jt5 jt5Var) {
        if (this.a.get()) {
            return Tasks.forException(new wj7("This detector is already closed!", 14));
        }
        if (jt5Var.b < 32 || jt5Var.c < 32) {
            return Tasks.forException(new wj7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new lpa(this, jt5Var), this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @lw7(b66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}

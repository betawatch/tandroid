// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class bn7 implements Closeable, u96 {
    public static final s33 e = new s33("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ip6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public bn7(ip6 ip6Var, Executor executor) {
        this.b = ip6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) ip6Var.b).incrementAndGet();
        ip6Var.a(executor, wqd.a, cancellationTokenSource.getToken()).addOnFailureListener(ohf.f);
    }

    public final synchronized Task c(qw5 qw5Var) {
        if (this.a.get()) {
            return Tasks.forException(new xm7("This detector is already closed!", 14));
        }
        if (qw5Var.b < 32 || qw5Var.c < 32) {
            return Tasks.forException(new xm7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new sta(this, qw5Var), this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @j08(l96.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}

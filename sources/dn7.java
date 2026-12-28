// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dn7 implements Closeable, ca6 {
    public static final q75 e = new q75("MobileVisionBase", "", (byte) 0);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final op6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public dn7(op6 op6Var, Executor executor) {
        this.b = op6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) op6Var.b).incrementAndGet();
        op6Var.a(executor, udg.a, cancellationTokenSource.getToken()).addOnFailureListener(egi.f);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @t08(t96.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(zw5 zw5Var) {
        if (this.a.get()) {
            return Tasks.forException(new zm7("This detector is already closed!", 14));
        }
        if (zw5Var.b < 32 || zw5Var.c < 32) {
            return Tasks.forException(new zm7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new zra(this, zw5Var), this.c.getToken());
    }
}

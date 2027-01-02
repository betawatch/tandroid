// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class nh7 implements Closeable, q46 {
    public static final k5 e = new k5("MobileVisionBase", "", (byte) 3);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ok6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public nh7(ok6 ok6Var, Executor executor) {
        this.b = ok6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) ok6Var.b).incrementAndGet();
        ok6Var.a(executor, yog.a, cancellationTokenSource.getToken()).addOnFailureListener(cri.f);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @mv7(h46.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.u(this.d);
        }
    }

    public final synchronized Task d(tr5 tr5Var) {
        if (this.a.get()) {
            return Tasks.forException(new jh7("This detector is already closed!", 14));
        }
        if (tr5Var.b < 32 || tr5Var.c < 32) {
            return Tasks.forException(new jh7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new eia(this, tr5Var), this.c.getToken());
    }
}

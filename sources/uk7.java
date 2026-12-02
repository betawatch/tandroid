// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class uk7 implements Closeable, e76 {
    public static final w23 e = new w23("MobileVisionBase", "", (byte) 1);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final rm6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public uk7(rm6 rm6Var, Executor executor) {
        this.b = rm6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) rm6Var.b).incrementAndGet();
        rm6Var.a(executor, ymd.a, cancellationTokenSource.getToken()).addOnFailureListener(rdf.f);
    }

    public final synchronized Task c(du5 du5Var) {
        if (this.a.get()) {
            return Tasks.forException(new qk7("This detector is already closed!", 14));
        }
        if (du5Var.b < 32 || du5Var.c < 32) {
            return Tasks.forException(new qk7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new bqa(this, du5Var), this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @cx7(v66.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.g(this.d);
        }
    }
}

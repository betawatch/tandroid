// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class me3 extends m84 implements Executor {
    public static final me3 c = new me3();
    public static final g03 d;

    static {
        akc akcVar = akc.c;
        int i = drb.a;
        if (64 >= i) {
            i = 64;
        }
        d = akcVar.e(zaf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(u54.a, runnable);
    }

    @Override // g03
    public final String toString() {
        return "Dispatchers.IO";
    }
}

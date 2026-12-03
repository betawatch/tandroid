// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pd3 extends p74 implements Executor {
    public static final pd3 c = new pd3();
    public static final mz2 d;

    static {
        tfc tfcVar = tfc.c;
        int i = xmb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tfcVar.e(l6f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(x44.a, runnable);
    }

    @Override // mz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

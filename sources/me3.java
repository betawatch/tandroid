// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class me3 extends n84 implements Executor {
    public static final me3 c = new me3();
    public static final g03 d;

    static {
        ckc ckcVar = ckc.c;
        int i = hrb.a;
        if (64 >= i) {
            i = 64;
        }
        d = ckcVar.e(bbf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(v54.a, runnable);
    }

    @Override // g03
    public final String toString() {
        return "Dispatchers.IO";
    }
}

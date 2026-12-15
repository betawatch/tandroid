// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class me3 extends n84 implements Executor {
    public static final me3 c = new me3();
    public static final g03 d;

    static {
        ekc ekcVar = ekc.c;
        int i = jrb.a;
        if (64 >= i) {
            i = 64;
        }
        d = ekcVar.e(dbf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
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

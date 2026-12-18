// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gg3 extends kb4 implements Executor {
    public static final gg3 c = new gg3();
    public static final l13 d;

    static {
        usc uscVar = usc.c;
        int i = lzb.a;
        if (64 >= i) {
            i = 64;
        }
        d = uscVar.e(vlf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(o84.a, runnable);
    }

    @Override // l13
    public final String toString() {
        return "Dispatchers.IO";
    }
}

// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ae3 extends x74 implements Executor {
    public static final ae3 c = new ae3();
    public static final wz2 d;

    static {
        kic kicVar = kic.c;
        int i = ppb.a;
        if (64 >= i) {
            i = 64;
        }
        d = kicVar.e(e9f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(g54.a, runnable);
    }

    @Override // wz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cc3 extends z54 implements Executor {
    public static final cc3 c = new cc3();
    public static final ay2 d;

    static {
        sdc sdcVar = sdc.c;
        int i = zkb.a;
        if (64 >= i) {
            i = 64;
        }
        d = sdcVar.e(i4f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(g34.a, runnable);
    }

    @Override // ay2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bh3 extends ic4 implements Executor {
    public static final bh3 c = new bh3();
    public static final e23 d;

    static {
        uce uceVar = uce.c;
        int i = zzb.a;
        if (64 >= i) {
            i = 64;
        }
        d = uceVar.f(g6h.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(o94.a, runnable);
    }

    @Override // e23
    public final String toString() {
        return "Dispatchers.IO";
    }
}

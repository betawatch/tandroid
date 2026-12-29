// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ie3 extends v84 implements Executor {
    public static final ie3 c = new ie3();
    public static final mz2 d;

    static {
        p8f p8fVar = p8f.c;
        int i = prb.a;
        if (64 >= i) {
            i = 64;
        }
        d = p8fVar.f(y2i.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(a64.a, runnable);
    }

    @Override // mz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

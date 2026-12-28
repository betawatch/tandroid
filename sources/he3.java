// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class he3 extends u84 implements Executor {
    public static final he3 c = new he3();
    public static final kz2 d;

    static {
        x4f x4fVar = x4f.c;
        int i = ipb.a;
        if (64 >= i) {
            i = 64;
        }
        d = x4fVar.f(izh.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(z54.a, runnable);
    }

    @Override // kz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ch3 extends jc4 implements Executor {
    public static final ch3 c = new ch3();
    public static final f23 d;

    static {
        gee geeVar = gee.c;
        int i = g1c.a;
        if (64 >= i) {
            i = 64;
        }
        d = geeVar.f(u7h.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(p94.a, runnable);
    }

    @Override // f23
    public final String toString() {
        return "Dispatchers.IO";
    }
}

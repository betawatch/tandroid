// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class he3 extends k84 implements Executor {
    public static final he3 c = new he3();
    public static final d03 d;

    static {
        tmc tmcVar = tmc.c;
        int i = ptb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tmcVar.f(jef.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(t54.a, runnable);
    }

    @Override // d03
    public final String toString() {
        return "Dispatchers.IO";
    }
}

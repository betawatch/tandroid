// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rc3 extends u64 implements Executor {
    public static final rc3 c = new rc3();
    public static final xx2 d;

    static {
        tgf tgfVar = tgf.c;
        int i = ekb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tgfVar.f(fbi.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(c44.a, runnable);
    }

    @Override // xx2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

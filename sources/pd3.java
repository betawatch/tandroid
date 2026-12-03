// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pd3 extends p74 implements Executor {
    public static final pd3 c = new pd3();
    public static final mz2 d;

    static {
        ufc ufcVar = ufc.c;
        int i = ymb.a;
        if (64 >= i) {
            i = 64;
        }
        d = ufcVar.e(m6f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(x44.a, runnable);
    }

    @Override // mz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

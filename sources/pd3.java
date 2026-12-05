// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pd3 extends p74 implements Executor {
    public static final pd3 c = new pd3();
    public static final mz2 d;

    static {
        jhc jhcVar = jhc.c;
        int i = lob.a;
        if (64 >= i) {
            i = 64;
        }
        d = jhcVar.e(e8f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(y44.a, runnable);
    }

    @Override // mz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

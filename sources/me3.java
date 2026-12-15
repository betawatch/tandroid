// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class me3 extends k84 implements Executor {
    public static final me3 c = new me3();
    public static final g03 d;

    static {
        tjc tjcVar = tjc.c;
        int i = wqb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tjcVar.e(paf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(s54.a, runnable);
    }

    @Override // g03
    public final String toString() {
        return "Dispatchers.IO";
    }
}

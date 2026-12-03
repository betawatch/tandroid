// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qd3 extends q74 implements Executor {
    public static final qd3 c = new qd3();
    public static final nz2 d;

    static {
        ufc ufcVar = ufc.c;
        int i = ymb.a;
        if (64 >= i) {
            i = 64;
        }
        d = ufcVar.e(l6f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(y44.a, runnable);
    }

    @Override // nz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

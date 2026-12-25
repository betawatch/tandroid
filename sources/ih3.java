// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ih3 extends oc4 implements Executor {
    public static final ih3 c = new ih3();
    public static final l23 d;

    static {
        ttc ttcVar = ttc.c;
        int i = g0c.a;
        if (64 >= i) {
            i = 64;
        }
        d = ttcVar.f(anf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(t94.a, runnable);
    }

    @Override // l23
    public final String toString() {
        return "Dispatchers.IO";
    }
}

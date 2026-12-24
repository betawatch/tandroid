// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kh3 extends qc4 implements Executor {
    public static final kh3 c = new kh3();
    public static final n23 d;

    static {
        cvc cvcVar = cvc.c;
        int i = n1c.a;
        if (64 >= i) {
            i = 64;
        }
        d = cvcVar.f(iof.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(v94.a, runnable);
    }

    @Override // n23
    public final String toString() {
        return "Dispatchers.IO";
    }
}

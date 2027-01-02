// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nb3 extends c54 implements Executor {
    public static final nb3 c = new nb3();
    public static final xw2 d;

    static {
        sgf sgfVar = sgf.c;
        int i = web.a;
        if (64 >= i) {
            i = 64;
        }
        d = sgfVar.f(aci.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(j24.a, runnable);
    }

    @Override // xw2
    public final String toString() {
        return "Dispatchers.IO";
    }
}

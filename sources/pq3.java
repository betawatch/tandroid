// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pq3 implements Executor {
    public static final pq3 a;
    public static final /* synthetic */ pq3[] b;

    static {
        pq3 pq3Var = new pq3("INSTANCE", 0);
        a = pq3Var;
        b = new pq3[]{pq3Var};
    }

    public static pq3 valueOf(String str) {
        return (pq3) Enum.valueOf(pq3.class, str);
    }

    public static pq3[] values() {
        return (pq3[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}

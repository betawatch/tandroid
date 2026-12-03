// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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

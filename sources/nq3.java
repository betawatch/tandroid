// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nq3 implements Executor {
    public static final nq3 a;
    public static final /* synthetic */ nq3[] b;

    static {
        nq3 nq3Var = new nq3("INSTANCE", 0);
        a = nq3Var;
        b = new nq3[]{nq3Var};
    }

    public static nq3 valueOf(String str) {
        return (nq3) Enum.valueOf(nq3.class, str);
    }

    public static nq3[] values() {
        return (nq3[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}

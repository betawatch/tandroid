// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class du3 implements Executor {
    public static final du3 a;
    public static final /* synthetic */ du3[] b;

    static {
        du3 du3Var = new du3("INSTANCE", 0);
        a = du3Var;
        b = new du3[]{du3Var};
    }

    public static du3 valueOf(String str) {
        return (du3) Enum.valueOf(du3.class, str);
    }

    public static du3[] values() {
        return (du3[]) b.clone();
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

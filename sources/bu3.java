// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bu3 implements Executor {
    public static final bu3 a;
    public static final /* synthetic */ bu3[] b;

    static {
        bu3 bu3Var = new bu3("INSTANCE", 0);
        a = bu3Var;
        b = new bu3[]{bu3Var};
    }

    public static bu3 valueOf(String str) {
        return (bu3) Enum.valueOf(bu3.class, str);
    }

    public static bu3[] values() {
        return (bu3[]) b.clone();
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

// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cv3 implements Executor {
    public static final cv3 a;
    public static final /* synthetic */ cv3[] b;

    static {
        cv3 cv3Var = new cv3("INSTANCE", 0);
        a = cv3Var;
        b = new cv3[]{cv3Var};
    }

    public static cv3 valueOf(String str) {
        return (cv3) Enum.valueOf(cv3.class, str);
    }

    public static cv3[] values() {
        return (cv3[]) b.clone();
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

// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lr3 implements Executor {
    public static final lr3 a;
    public static final /* synthetic */ lr3[] b;

    static {
        lr3 lr3Var = new lr3("INSTANCE", 0);
        a = lr3Var;
        b = new lr3[]{lr3Var};
    }

    public static lr3 valueOf(String str) {
        return (lr3) Enum.valueOf(lr3.class, str);
    }

    public static lr3[] values() {
        return (lr3[]) b.clone();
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

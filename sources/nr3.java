// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nr3 implements Executor {
    public static final nr3 a;
    public static final /* synthetic */ nr3[] b;

    static {
        nr3 nr3Var = new nr3("INSTANCE", 0);
        a = nr3Var;
        b = new nr3[]{nr3Var};
    }

    public static nr3 valueOf(String str) {
        return (nr3) Enum.valueOf(nr3.class, str);
    }

    public static nr3[] values() {
        return (nr3[]) b.clone();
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

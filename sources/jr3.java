// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jr3 implements Executor {
    public static final jr3 a;
    public static final /* synthetic */ jr3[] b;

    static {
        jr3 jr3Var = new jr3("INSTANCE", 0);
        a = jr3Var;
        b = new jr3[]{jr3Var};
    }

    public static jr3 valueOf(String str) {
        return (jr3) Enum.valueOf(jr3.class, str);
    }

    public static jr3[] values() {
        return (jr3[]) b.clone();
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

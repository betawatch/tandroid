// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class or3 implements Executor {
    public static final or3 a;
    public static final /* synthetic */ or3[] b;

    static {
        or3 or3Var = new or3("INSTANCE", 0);
        a = or3Var;
        b = new or3[]{or3Var};
    }

    public static or3 valueOf(String str) {
        return (or3) Enum.valueOf(or3.class, str);
    }

    public static or3[] values() {
        return (or3[]) b.clone();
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

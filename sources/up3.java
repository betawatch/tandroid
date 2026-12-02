// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class up3 implements Executor {
    public static final up3 a;
    public static final /* synthetic */ up3[] b;

    static {
        up3 up3Var = new up3("INSTANCE", 0);
        a = up3Var;
        b = new up3[]{up3Var};
    }

    public static up3 valueOf(String str) {
        return (up3) Enum.valueOf(up3.class, str);
    }

    public static up3[] values() {
        return (up3[]) b.clone();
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

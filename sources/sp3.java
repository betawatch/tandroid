// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sp3 implements Executor {
    public static final sp3 a;
    public static final /* synthetic */ sp3[] b;

    static {
        sp3 sp3Var = new sp3("INSTANCE", 0);
        a = sp3Var;
        b = new sp3[]{sp3Var};
    }

    public static sp3 valueOf(String str) {
        return (sp3) Enum.valueOf(sp3.class, str);
    }

    public static sp3[] values() {
        return (sp3[]) b.clone();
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

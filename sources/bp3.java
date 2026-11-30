// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bp3 implements Executor {
    public static final bp3 a;
    public static final /* synthetic */ bp3[] b;

    static {
        bp3 bp3Var = new bp3("INSTANCE", 0);
        a = bp3Var;
        b = new bp3[]{bp3Var};
    }

    public static bp3 valueOf(String str) {
        return (bp3) Enum.valueOf(bp3.class, str);
    }

    public static bp3[] values() {
        return (bp3[]) b.clone();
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

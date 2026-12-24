// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pr3 implements Executor {
    public static final pr3 a;
    public static final /* synthetic */ pr3[] b;

    static {
        pr3 pr3Var = new pr3("INSTANCE", 0);
        a = pr3Var;
        b = new pr3[]{pr3Var};
    }

    public static pr3 valueOf(String str) {
        return (pr3) Enum.valueOf(pr3.class, str);
    }

    public static pr3[] values() {
        return (pr3[]) b.clone();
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

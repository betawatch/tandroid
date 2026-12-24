// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class g4e implements Executor {
    public static final g4e a;
    public static final /* synthetic */ g4e[] b;

    static {
        g4e g4eVar = new g4e("INSTANCE", 0);
        a = g4eVar;
        b = new g4e[]{g4eVar};
    }

    public static g4e[] values() {
        return (g4e[]) b.clone();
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

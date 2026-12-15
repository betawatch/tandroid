// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u0e implements Executor {
    public static final u0e a;
    public static final /* synthetic */ u0e[] b;

    static {
        u0e u0eVar = new u0e("INSTANCE", 0);
        a = u0eVar;
        b = new u0e[]{u0eVar};
    }

    public static u0e[] values() {
        return (u0e[]) b.clone();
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

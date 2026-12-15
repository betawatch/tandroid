// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class i0e implements Executor {
    public static final i0e a;
    public static final /* synthetic */ i0e[] b;

    static {
        i0e i0eVar = new i0e("INSTANCE", 0);
        a = i0eVar;
        b = new i0e[]{i0eVar};
    }

    public static i0e[] values() {
        return (i0e[]) b.clone();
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

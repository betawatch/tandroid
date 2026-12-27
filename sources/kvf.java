// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kvf implements Executor {
    public static final kvf a;
    public static final /* synthetic */ kvf[] b;

    static {
        kvf kvfVar = new kvf("INSTANCE", 0);
        a = kvfVar;
        b = new kvf[]{kvfVar};
    }

    public static kvf[] values() {
        return (kvf[]) b.clone();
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

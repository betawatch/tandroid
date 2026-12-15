// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s0e implements Executor {
    public static final s0e a;
    public static final /* synthetic */ s0e[] b;

    static {
        s0e s0eVar = new s0e("INSTANCE", 0);
        a = s0eVar;
        b = new s0e[]{s0eVar};
    }

    public static s0e[] values() {
        return (s0e[]) b.clone();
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

// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bv3 implements Executor {
    public static final bv3 a;
    public static final /* synthetic */ bv3[] b;

    static {
        bv3 bv3Var = new bv3("INSTANCE", 0);
        a = bv3Var;
        b = new bv3[]{bv3Var};
    }

    public static bv3 valueOf(String str) {
        return (bv3) Enum.valueOf(bv3.class, str);
    }

    public static bv3[] values() {
        return (bv3[]) b.clone();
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

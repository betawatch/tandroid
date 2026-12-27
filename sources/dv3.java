// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dv3 implements Executor {
    public static final dv3 a;
    public static final /* synthetic */ dv3[] b;

    static {
        dv3 dv3Var = new dv3("INSTANCE", 0);
        a = dv3Var;
        b = new dv3[]{dv3Var};
    }

    public static dv3 valueOf(String str) {
        return (dv3) Enum.valueOf(dv3.class, str);
    }

    public static dv3[] values() {
        return (dv3[]) b.clone();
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

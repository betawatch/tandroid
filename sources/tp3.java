// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tp3 implements Executor {
    public static final tp3 a;
    public static final /* synthetic */ tp3[] b;

    static {
        tp3 tp3Var = new tp3("INSTANCE", 0);
        a = tp3Var;
        b = new tp3[]{tp3Var};
    }

    public static tp3 valueOf(String str) {
        return (tp3) Enum.valueOf(tp3.class, str);
    }

    public static tp3[] values() {
        return (tp3[]) b.clone();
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

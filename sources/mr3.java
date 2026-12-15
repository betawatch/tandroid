// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mr3 implements Executor {
    public static final mr3 a;
    public static final /* synthetic */ mr3[] b;

    static {
        mr3 mr3Var = new mr3("INSTANCE", 0);
        a = mr3Var;
        b = new mr3[]{mr3Var};
    }

    public static mr3 valueOf(String str) {
        return (mr3) Enum.valueOf(mr3.class, str);
    }

    public static mr3[] values() {
        return (mr3[]) b.clone();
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

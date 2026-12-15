// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

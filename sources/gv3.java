// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gv3 implements Executor {
    public static final gv3 a;
    public static final /* synthetic */ gv3[] b;

    static {
        gv3 gv3Var = new gv3("INSTANCE", 0);
        a = gv3Var;
        b = new gv3[]{gv3Var};
    }

    public static gv3 valueOf(String str) {
        return (gv3) Enum.valueOf(gv3.class, str);
    }

    public static gv3[] values() {
        return (gv3[]) b.clone();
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

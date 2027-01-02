// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dp3 implements Executor {
    public static final dp3 a;
    public static final /* synthetic */ dp3[] b;

    static {
        dp3 dp3Var = new dp3("INSTANCE", 0);
        a = dp3Var;
        b = new dp3[]{dp3Var};
    }

    public static dp3 valueOf(String str) {
        return (dp3) Enum.valueOf(dp3.class, str);
    }

    public static dp3[] values() {
        return (dp3[]) b.clone();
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

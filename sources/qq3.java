// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qq3 implements Executor {
    public static final qq3 a;
    public static final /* synthetic */ qq3[] b;

    static {
        qq3 qq3Var = new qq3("INSTANCE", 0);
        a = qq3Var;
        b = new qq3[]{qq3Var};
    }

    public static qq3 valueOf(String str) {
        return (qq3) Enum.valueOf(qq3.class, str);
    }

    public static qq3[] values() {
        return (qq3[]) b.clone();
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

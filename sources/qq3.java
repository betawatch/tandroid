// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

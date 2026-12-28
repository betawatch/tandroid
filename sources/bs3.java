// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bs3 implements Executor {
    public static final bs3 a;
    public static final /* synthetic */ bs3[] b;

    static {
        bs3 bs3Var = new bs3("INSTANCE", 0);
        a = bs3Var;
        b = new bs3[]{bs3Var};
    }

    public static bs3 valueOf(String str) {
        return (bs3) Enum.valueOf(bs3.class, str);
    }

    public static bs3[] values() {
        return (bs3[]) b.clone();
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

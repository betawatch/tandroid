// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class or3 implements Executor {
    public static final or3 a;
    public static final /* synthetic */ or3[] b;

    static {
        or3 or3Var = new or3("INSTANCE", 0);
        a = or3Var;
        b = new or3[]{or3Var};
    }

    public static or3 valueOf(String str) {
        return (or3) Enum.valueOf(or3.class, str);
    }

    public static or3[] values() {
        return (or3[]) b.clone();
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

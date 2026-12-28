// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ds3 implements Executor {
    public static final ds3 a;
    public static final /* synthetic */ ds3[] b;

    static {
        ds3 ds3Var = new ds3("INSTANCE", 0);
        a = ds3Var;
        b = new ds3[]{ds3Var};
    }

    public static ds3 valueOf(String str) {
        return (ds3) Enum.valueOf(ds3.class, str);
    }

    public static ds3[] values() {
        return (ds3[]) b.clone();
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

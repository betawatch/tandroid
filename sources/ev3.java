// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ev3 implements Executor {
    public static final ev3 a;
    public static final /* synthetic */ ev3[] b;

    static {
        ev3 ev3Var = new ev3("INSTANCE", 0);
        a = ev3Var;
        b = new ev3[]{ev3Var};
    }

    public static ev3 valueOf(String str) {
        return (ev3) Enum.valueOf(ev3.class, str);
    }

    public static ev3[] values() {
        return (ev3[]) b.clone();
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

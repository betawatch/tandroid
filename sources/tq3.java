// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tq3 implements Executor {
    public static final tq3 a;
    public static final /* synthetic */ tq3[] b;

    static {
        tq3 tq3Var = new tq3("INSTANCE", 0);
        a = tq3Var;
        b = new tq3[]{tq3Var};
    }

    public static tq3 valueOf(String str) {
        return (tq3) Enum.valueOf(tq3.class, str);
    }

    public static tq3[] values() {
        return (tq3[]) b.clone();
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

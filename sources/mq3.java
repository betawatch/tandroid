// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mq3 implements Executor {
    public static final mq3 a;
    public static final /* synthetic */ mq3[] b;

    static {
        mq3 mq3Var = new mq3("INSTANCE", 0);
        a = mq3Var;
        b = new mq3[]{mq3Var};
    }

    public static mq3 valueOf(String str) {
        return (mq3) Enum.valueOf(mq3.class, str);
    }

    public static mq3[] values() {
        return (mq3[]) b.clone();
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

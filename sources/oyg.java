// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oyg implements Executor {
    public static final oyg a;
    public static final /* synthetic */ oyg[] b;

    static {
        oyg oygVar = new oyg("INSTANCE", 0);
        a = oygVar;
        b = new oyg[]{oygVar};
    }

    public static oyg[] values() {
        return (oyg[]) b.clone();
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

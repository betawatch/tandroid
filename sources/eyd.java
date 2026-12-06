// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eyd implements Executor {
    public static final eyd a;
    public static final /* synthetic */ eyd[] b;

    static {
        eyd eydVar = new eyd("INSTANCE", 0);
        a = eydVar;
        b = new eyd[]{eydVar};
    }

    public static eyd[] values() {
        return (eyd[]) b.clone();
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

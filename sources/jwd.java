// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jwd implements Executor {
    public static final jwd a;
    public static final /* synthetic */ jwd[] b;

    static {
        jwd jwdVar = new jwd("INSTANCE", 0);
        a = jwdVar;
        b = new jwd[]{jwdVar};
    }

    public static jwd[] values() {
        return (jwd[]) b.clone();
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

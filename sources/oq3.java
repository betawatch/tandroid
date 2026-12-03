// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oq3 implements Executor {
    public static final oq3 a;
    public static final /* synthetic */ oq3[] b;

    static {
        oq3 oq3Var = new oq3("INSTANCE", 0);
        a = oq3Var;
        b = new oq3[]{oq3Var};
    }

    public static oq3 valueOf(String str) {
        return (oq3) Enum.valueOf(oq3.class, str);
    }

    public static oq3[] values() {
        return (oq3[]) b.clone();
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

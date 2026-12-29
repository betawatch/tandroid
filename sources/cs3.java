// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cs3 implements Executor {
    public static final cs3 a;
    public static final /* synthetic */ cs3[] b;

    static {
        cs3 cs3Var = new cs3("INSTANCE", 0);
        a = cs3Var;
        b = new cs3[]{cs3Var};
    }

    public static cs3 valueOf(String str) {
        return (cs3) Enum.valueOf(cs3.class, str);
    }

    public static cs3[] values() {
        return (cs3[]) b.clone();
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

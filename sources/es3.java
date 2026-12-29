// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class es3 implements Executor {
    public static final es3 a;
    public static final /* synthetic */ es3[] b;

    static {
        es3 es3Var = new es3("INSTANCE", 0);
        a = es3Var;
        b = new es3[]{es3Var};
    }

    public static es3 valueOf(String str) {
        return (es3) Enum.valueOf(es3.class, str);
    }

    public static es3[] values() {
        return (es3[]) b.clone();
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

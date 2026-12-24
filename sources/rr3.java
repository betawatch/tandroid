// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rr3 implements Executor {
    public static final rr3 a;
    public static final /* synthetic */ rr3[] b;

    static {
        rr3 rr3Var = new rr3("INSTANCE", 0);
        a = rr3Var;
        b = new rr3[]{rr3Var};
    }

    public static rr3 valueOf(String str) {
        return (rr3) Enum.valueOf(rr3.class, str);
    }

    public static rr3[] values() {
        return (rr3[]) b.clone();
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

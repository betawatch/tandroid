// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kv3 implements Executor {
    public static final kv3 a;
    public static final /* synthetic */ kv3[] b;

    static {
        kv3 kv3Var = new kv3("INSTANCE", 0);
        a = kv3Var;
        b = new kv3[]{kv3Var};
    }

    public static kv3 valueOf(String str) {
        return (kv3) Enum.valueOf(kv3.class, str);
    }

    public static kv3[] values() {
        return (kv3[]) b.clone();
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

// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kcc implements Executor {
    public static final kcc a;
    public static final Handler b;
    public static final /* synthetic */ kcc[] c;

    static {
        kcc kccVar = new kcc("INSTANCE", 0);
        a = kccVar;
        c = new kcc[]{kccVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static kcc valueOf(String str) {
        return (kcc) Enum.valueOf(kcc.class, str);
    }

    public static kcc[] values() {
        return (kcc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

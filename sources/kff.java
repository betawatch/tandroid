// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kff implements Executor {
    public static final kff a;
    public static final Handler b;
    public static final /* synthetic */ kff[] c;

    static {
        kff kffVar = new kff("INSTANCE", 0);
        a = kffVar;
        c = new kff[]{kffVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static kff valueOf(String str) {
        return (kff) Enum.valueOf(kff.class, str);
    }

    public static kff[] values() {
        return (kff[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

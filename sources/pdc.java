// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pdc implements Executor {
    public static final pdc a;
    public static final Handler b;
    public static final /* synthetic */ pdc[] c;

    static {
        pdc pdcVar = new pdc("INSTANCE", 0);
        a = pdcVar;
        c = new pdc[]{pdcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static pdc valueOf(String str) {
        return (pdc) Enum.valueOf(pdc.class, str);
    }

    public static pdc[] values() {
        return (pdc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

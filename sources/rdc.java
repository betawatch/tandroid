// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rdc implements Executor {
    public static final rdc a;
    public static final Handler b;
    public static final /* synthetic */ rdc[] c;

    static {
        rdc rdcVar = new rdc("INSTANCE", 0);
        a = rdcVar;
        c = new rdc[]{rdcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static rdc valueOf(String str) {
        return (rdc) Enum.valueOf(rdc.class, str);
    }

    public static rdc[] values() {
        return (rdc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

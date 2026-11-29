// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class obc implements Executor {
    public static final obc a;
    public static final Handler b;
    public static final /* synthetic */ obc[] c;

    static {
        obc obcVar = new obc("INSTANCE", 0);
        a = obcVar;
        c = new obc[]{obcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static obc valueOf(String str) {
        return (obc) Enum.valueOf(obc.class, str);
    }

    public static obc[] values() {
        return (obc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

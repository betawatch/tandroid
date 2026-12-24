// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ilc implements Executor {
    public static final ilc a;
    public static final Handler b;
    public static final /* synthetic */ ilc[] c;

    static {
        ilc ilcVar = new ilc("INSTANCE", 0);
        a = ilcVar;
        c = new ilc[]{ilcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static ilc valueOf(String str) {
        return (ilc) Enum.valueOf(ilc.class, str);
    }

    public static ilc[] values() {
        return (ilc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

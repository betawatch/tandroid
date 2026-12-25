// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class isc implements Executor {
    public static final isc a;
    public static final Handler b;
    public static final /* synthetic */ isc[] c;

    static {
        isc iscVar = new isc("INSTANCE", 0);
        a = iscVar;
        c = new isc[]{iscVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static isc valueOf(String str) {
        return (isc) Enum.valueOf(isc.class, str);
    }

    public static isc[] values() {
        return (isc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

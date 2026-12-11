// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qgc implements Executor {
    public static final qgc a;
    public static final Handler b;
    public static final /* synthetic */ qgc[] c;

    static {
        qgc qgcVar = new qgc("INSTANCE", 0);
        a = qgcVar;
        c = new qgc[]{qgcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static qgc valueOf(String str) {
        return (qgc) Enum.valueOf(qgc.class, str);
    }

    public static qgc[] values() {
        return (qgc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

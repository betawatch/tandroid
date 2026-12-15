// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qic implements Executor {
    public static final qic a;
    public static final Handler b;
    public static final /* synthetic */ qic[] c;

    static {
        qic qicVar = new qic("INSTANCE", 0);
        a = qicVar;
        c = new qic[]{qicVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static qic valueOf(String str) {
        return (qic) Enum.valueOf(qic.class, str);
    }

    public static qic[] values() {
        return (qic[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

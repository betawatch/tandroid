// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jic implements Executor {
    public static final jic a;
    public static final Handler b;
    public static final /* synthetic */ jic[] c;

    static {
        jic jicVar = new jic("INSTANCE", 0);
        a = jicVar;
        c = new jic[]{jicVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static jic valueOf(String str) {
        return (jic) Enum.valueOf(jic.class, str);
    }

    public static jic[] values() {
        return (jic[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

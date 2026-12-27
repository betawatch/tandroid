// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jbe implements Executor {
    public static final jbe a;
    public static final Handler b;
    public static final /* synthetic */ jbe[] c;

    static {
        jbe jbeVar = new jbe("INSTANCE", 0);
        a = jbeVar;
        c = new jbe[]{jbeVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static jbe valueOf(String str) {
        return (jbe) Enum.valueOf(jbe.class, str);
    }

    public static jbe[] values() {
        return (jbe[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

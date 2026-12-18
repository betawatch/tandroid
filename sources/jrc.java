// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jrc implements Executor {
    public static final jrc a;
    public static final Handler b;
    public static final /* synthetic */ jrc[] c;

    static {
        jrc jrcVar = new jrc("INSTANCE", 0);
        a = jrcVar;
        c = new jrc[]{jrcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static jrc valueOf(String str) {
        return (jrc) Enum.valueOf(jrc.class, str);
    }

    public static jrc[] values() {
        return (jrc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

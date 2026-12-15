// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sic implements Executor {
    public static final sic a;
    public static final Handler b;
    public static final /* synthetic */ sic[] c;

    static {
        sic sicVar = new sic("INSTANCE", 0);
        a = sicVar;
        c = new sic[]{sicVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static sic valueOf(String str) {
        return (sic) Enum.valueOf(sic.class, str);
    }

    public static sic[] values() {
        return (sic[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

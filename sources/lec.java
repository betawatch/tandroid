// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lec implements Executor {
    public static final lec a;
    public static final Handler b;
    public static final /* synthetic */ lec[] c;

    static {
        lec lecVar = new lec("INSTANCE", 0);
        a = lecVar;
        c = new lec[]{lecVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static lec valueOf(String str) {
        return (lec) Enum.valueOf(lec.class, str);
    }

    public static lec[] values() {
        return (lec[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

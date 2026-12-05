// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bgc implements Executor {
    public static final bgc a;
    public static final Handler b;
    public static final /* synthetic */ bgc[] c;

    static {
        bgc bgcVar = new bgc("INSTANCE", 0);
        a = bgcVar;
        c = new bgc[]{bgcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static bgc valueOf(String str) {
        return (bgc) Enum.valueOf(bgc.class, str);
    }

    public static bgc[] values() {
        return (bgc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

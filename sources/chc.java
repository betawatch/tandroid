// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class chc implements Executor {
    public static final chc a;
    public static final Handler b;
    public static final /* synthetic */ chc[] c;

    static {
        chc chcVar = new chc("INSTANCE", 0);
        a = chcVar;
        c = new chc[]{chcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static chc valueOf(String str) {
        return (chc) Enum.valueOf(chc.class, str);
    }

    public static chc[] values() {
        return (chc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

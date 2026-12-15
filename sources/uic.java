// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uic implements Executor {
    public static final uic a;
    public static final Handler b;
    public static final /* synthetic */ uic[] c;

    static {
        uic uicVar = new uic("INSTANCE", 0);
        a = uicVar;
        c = new uic[]{uicVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static uic valueOf(String str) {
        return (uic) Enum.valueOf(uic.class, str);
    }

    public static uic[] values() {
        return (uic[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

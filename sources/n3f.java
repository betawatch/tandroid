// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n3f implements Executor {
    public static final n3f a;
    public static final Handler b;
    public static final /* synthetic */ n3f[] c;

    static {
        n3f n3fVar = new n3f("INSTANCE", 0);
        a = n3fVar;
        c = new n3f[]{n3fVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static n3f valueOf(String str) {
        return (n3f) Enum.valueOf(n3f.class, str);
    }

    public static n3f[] values() {
        return (n3f[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

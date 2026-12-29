// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f7f implements Executor {
    public static final f7f a;
    public static final Handler b;
    public static final /* synthetic */ f7f[] c;

    static {
        f7f f7fVar = new f7f("INSTANCE", 0);
        a = f7fVar;
        c = new f7f[]{f7fVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static f7f valueOf(String str) {
        return (f7f) Enum.valueOf(f7f.class, str);
    }

    public static f7f[] values() {
        return (f7f[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jff implements Executor {
    public static final jff a;
    public static final Handler b;
    public static final /* synthetic */ jff[] c;

    static {
        jff jffVar = new jff("INSTANCE", 0);
        a = jffVar;
        c = new jff[]{jffVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static jff valueOf(String str) {
        return (jff) Enum.valueOf(jff.class, str);
    }

    public static jff[] values() {
        return (jff[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

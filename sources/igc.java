// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class igc implements Executor {
    public static final igc a;
    public static final Handler b;
    public static final /* synthetic */ igc[] c;

    static {
        igc igcVar = new igc("INSTANCE", 0);
        a = igcVar;
        c = new igc[]{igcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static igc valueOf(String str) {
        return (igc) Enum.valueOf(igc.class, str);
    }

    public static igc[] values() {
        return (igc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

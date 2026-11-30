// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dbc implements Executor {
    public static final dbc a;
    public static final Handler b;
    public static final /* synthetic */ dbc[] c;

    static {
        dbc dbcVar = new dbc("INSTANCE", 0);
        a = dbcVar;
        c = new dbc[]{dbcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static dbc valueOf(String str) {
        return (dbc) Enum.valueOf(dbc.class, str);
    }

    public static dbc[] values() {
        return (dbc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

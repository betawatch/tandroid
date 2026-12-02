// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mec implements Executor {
    public static final mec a;
    public static final Handler b;
    public static final /* synthetic */ mec[] c;

    static {
        mec mecVar = new mec("INSTANCE", 0);
        a = mecVar;
        c = new mec[]{mecVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static mec valueOf(String str) {
        return (mec) Enum.valueOf(mec.class, str);
    }

    public static mec[] values() {
        return (mec[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

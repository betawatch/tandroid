// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rtc implements Executor {
    public static final rtc a;
    public static final Handler b;
    public static final /* synthetic */ rtc[] c;

    static {
        rtc rtcVar = new rtc("INSTANCE", 0);
        a = rtcVar;
        c = new rtc[]{rtcVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static rtc valueOf(String str) {
        return (rtc) Enum.valueOf(rtc.class, str);
    }

    public static rtc[] values() {
        return (rtc[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class pe3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (pe3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (pe3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (pe3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (pe3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

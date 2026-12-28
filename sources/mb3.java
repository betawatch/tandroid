// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class mb3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (mb3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (mb3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (mb3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (mb3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

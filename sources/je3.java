// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class je3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (je3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (je3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (je3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (je3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

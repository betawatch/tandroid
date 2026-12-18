// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class nd3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (nd3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (nd3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (nd3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (nd3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ie3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (ie3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (ie3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (ie3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (ie3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

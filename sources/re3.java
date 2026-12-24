// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class re3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (re3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (re3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (re3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (re3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

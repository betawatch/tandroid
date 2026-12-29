// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class nb3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (nb3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (nb3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (nb3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (nb3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

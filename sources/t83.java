// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class t83 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (t83.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (t83.class) {
        }
    }

    public static synchronized void c() {
        synchronized (t83.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (t83.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}

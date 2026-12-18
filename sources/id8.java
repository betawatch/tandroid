// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class id8 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = jd8.d;
        boolean z = true;
        if (!vde.a("robolectric", Build.FINGERPRINT) && (((classLoader = jd8.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class n58 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = o58.d;
        boolean z = true;
        if (!m0e.a("robolectric", Build.FINGERPRINT) && (((classLoader = o58.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

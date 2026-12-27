// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class se8 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = te8.d;
        boolean z = true;
        if (!xzf.a("robolectric", Build.FINGERPRINT) && (((classLoader = te8.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

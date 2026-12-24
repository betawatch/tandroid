// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class l88 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = m88.d;
        boolean z = true;
        if (!b6e.a("robolectric", Build.FINGERPRINT) && (((classLoader = m88.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class l28 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = m28.d;
        boolean z = true;
        if (!gxd.a("robolectric", Build.FINGERPRINT) && (((classLoader = m28.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

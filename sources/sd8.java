// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class sd8 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = td8.d;
        boolean z = true;
        if (!jyf.a("robolectric", Build.FINGERPRINT) && (((classLoader = td8.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

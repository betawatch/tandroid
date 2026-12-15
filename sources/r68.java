// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class r68 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = s68.d;
        boolean z = true;
        if (!p2e.a("robolectric", Build.FINGERPRINT) && (((classLoader = s68.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class m28 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = n28.d;
        boolean z = true;
        if (!hxd.a("robolectric", Build.FINGERPRINT) && (((classLoader = n28.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

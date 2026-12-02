// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

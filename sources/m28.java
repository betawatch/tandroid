// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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

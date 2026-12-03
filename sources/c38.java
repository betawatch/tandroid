// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class c38 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = d38.d;
        boolean z = true;
        if (!gyd.a("robolectric", Build.FINGERPRINT) && (((classLoader = d38.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

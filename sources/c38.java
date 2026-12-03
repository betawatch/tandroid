// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class c38 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = d38.d;
        boolean z = true;
        if (!hyd.a("robolectric", Build.FINGERPRINT) && (((classLoader = d38.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class g48 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = h48.d;
        boolean z = true;
        if (!r1h.a("robolectric", Build.FINGERPRINT) && (((classLoader = h48.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

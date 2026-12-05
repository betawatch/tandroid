// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class k48 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = l48.d;
        boolean z = true;
        if (!wzd.a("robolectric", Build.FINGERPRINT) && (((classLoader = l48.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

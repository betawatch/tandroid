// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class o68 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = p68.d;
        boolean z = true;
        if (!f2e.a("robolectric", Build.FINGERPRINT) && (((classLoader = p68.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

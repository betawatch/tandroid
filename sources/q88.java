// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class q88 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = r88.d;
        boolean z = true;
        if (!aug.a("robolectric", Build.FINGERPRINT) && (((classLoader = r88.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

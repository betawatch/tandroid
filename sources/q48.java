// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class q48 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = r48.d;
        boolean z = true;
        if (!a0e.a("robolectric", Build.FINGERPRINT) && (((classLoader = r48.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class q18 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = r18.d;
        boolean z = true;
        if (!k1h.a("robolectric", Build.FINGERPRINT) && (((classLoader = r18.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}

// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class mlg {
    public static so6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new so6(new vo6(dk0.j(configuration))) : so6.a(configuration.locale);
    }
}

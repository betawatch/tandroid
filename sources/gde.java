// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class gde {
    public static yi6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new yi6(new bj6(ui0.j(configuration))) : yi6.a(configuration.locale);
    }
}

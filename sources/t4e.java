// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class t4e {
    public static xe6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new xe6(new af6(vh0.j(configuration))) : xe6.a(configuration.locale);
    }
}

// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class s5e {
    public static qf6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new qf6(new tf6(ii0.j(configuration))) : qf6.a(configuration.locale);
    }
}

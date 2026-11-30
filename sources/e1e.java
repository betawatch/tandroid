// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class e1e {
    public static uc6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new uc6(new xc6(lh0.i(configuration))) : uc6.a(configuration.locale);
    }
}

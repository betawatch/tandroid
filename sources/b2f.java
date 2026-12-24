// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class b2f {
    public static zo6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new zo6(new cp6(gk0.j(configuration))) : zo6.a(configuration.locale);
    }
}

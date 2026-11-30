// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class j3e {
    public static zd6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new zd6(new ce6(lh0.i(configuration))) : zd6.a(configuration.locale);
    }
}

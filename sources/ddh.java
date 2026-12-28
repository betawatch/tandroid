// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ddh {
    public static mi6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new mi6(new pi6(kj0.j(configuration))) : mi6.a(configuration.locale);
    }
}

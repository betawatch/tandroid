// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class g8e {
    public static mh6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new mh6(new ph6(ti0.j(configuration))) : mh6.a(configuration.locale);
    }
}

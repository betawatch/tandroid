// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class i7e {
    public static cg6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new cg6(new fg6(ji0.j(configuration))) : cg6.a(configuration.locale);
    }
}

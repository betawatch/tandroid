// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fkg {
    public static qo6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new qo6(new to6(dk0.j(configuration))) : qo6.a(configuration.locale);
    }
}

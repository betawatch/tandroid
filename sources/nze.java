// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class nze {
    public static qn6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new qn6(new tn6(gj0.j(configuration))) : qn6.a(configuration.locale);
    }
}

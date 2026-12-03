// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class s5e {
    public static sf6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new sf6(new vf6(ji0.j(configuration))) : sf6.a(configuration.locale);
    }
}

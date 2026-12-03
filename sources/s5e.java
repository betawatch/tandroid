// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class s5e {
    public static sf6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new sf6(new vf6(ji0.j(configuration))) : sf6.a(configuration.locale);
    }
}

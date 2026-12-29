// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class mgh {
    public static hj6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new hj6(new kj6(kj0.j(configuration))) : hj6.a(configuration.locale);
    }
}

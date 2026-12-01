// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class u4e {
    public static we6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new we6(new ze6(vh0.j(configuration))) : we6.a(configuration.locale);
    }
}

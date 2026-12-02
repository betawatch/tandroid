// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class u4e {
    public static we6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new we6(new ze6(vh0.j(configuration))) : we6.a(configuration.locale);
    }
}

// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class u4e {
    public static we6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new we6(new ze6(vh0.j(configuration))) : we6.a(configuration.locale);
    }
}

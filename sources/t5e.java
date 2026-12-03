// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class t5e {
    public static rf6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new rf6(new uf6(ii0.j(configuration))) : rf6.a(configuration.locale);
    }
}

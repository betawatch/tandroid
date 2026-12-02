// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class t5e {
    public static rf6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new rf6(new uf6(ii0.j(configuration))) : rf6.a(configuration.locale);
    }
}

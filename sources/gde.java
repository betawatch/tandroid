// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class gde {
    public static yi6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new yi6(new bj6(ui0.j(configuration))) : yi6.a(configuration.locale);
    }
}

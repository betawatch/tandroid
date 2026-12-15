// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class tp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static ki6 b(Configuration configuration) {
        return ki6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(ki6 ki6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(ki6Var.a.a()));
    }

    public static void d(Configuration configuration, ki6 ki6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(ki6Var.a.a()));
    }
}

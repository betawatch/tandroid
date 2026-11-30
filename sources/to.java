// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class to {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static zd6 b(Configuration configuration) {
        return zd6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(zd6 zd6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(zd6Var.a.a()));
    }

    public static void d(Configuration configuration, zd6 zd6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(zd6Var.a.a()));
    }
}

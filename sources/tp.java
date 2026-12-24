// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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

    public static yi6 b(Configuration configuration) {
        return yi6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(yi6 yi6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(yi6Var.a.a()));
    }

    public static void d(Configuration configuration, yi6 yi6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(yi6Var.a.a()));
    }
}

// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class sp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static lh6 b(Configuration configuration) {
        return lh6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(lh6 lh6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(lh6Var.a.a()));
    }

    public static void d(Configuration configuration, lh6 lh6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(lh6Var.a.a()));
    }
}

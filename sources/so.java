// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class so {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static we6 b(Configuration configuration) {
        return we6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(we6 we6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(we6Var.a.a()));
    }

    public static void d(Configuration configuration, we6 we6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(we6Var.a.a()));
    }
}

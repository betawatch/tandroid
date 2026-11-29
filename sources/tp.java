// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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

    public static pd6 b(Configuration configuration) {
        return pd6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(pd6 pd6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(pd6Var.a.a()));
    }

    public static void d(Configuration configuration, pd6 pd6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(pd6Var.a.a()));
    }
}

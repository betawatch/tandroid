// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class gp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static sf6 b(Configuration configuration) {
        return sf6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(sf6 sf6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(sf6Var.a.a()));
    }

    public static void d(Configuration configuration, sf6 sf6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(sf6Var.a.a()));
    }
}

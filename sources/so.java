// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    public static xe6 b(Configuration configuration) {
        return xe6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(xe6 xe6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(xe6Var.a.a()));
    }

    public static void d(Configuration configuration, xe6 xe6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(xe6Var.a.a()));
    }
}

// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class fp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static qf6 b(Configuration configuration) {
        return qf6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(qf6 qf6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(qf6Var.a.a()));
    }

    public static void d(Configuration configuration, qf6 qf6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(qf6Var.a.a()));
    }
}

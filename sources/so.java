// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

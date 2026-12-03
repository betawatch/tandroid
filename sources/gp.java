// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class lp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static hg6 b(Configuration configuration) {
        return hg6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(hg6 hg6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hg6Var.a.a()));
    }

    public static void d(Configuration configuration, hg6 hg6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(hg6Var.a.a()));
    }
}

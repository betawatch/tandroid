// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    public static hi6 b(Configuration configuration) {
        return hi6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(hi6 hi6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hi6Var.a.a()));
    }

    public static void d(Configuration configuration, hi6 hi6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(hi6Var.a.a()));
    }
}

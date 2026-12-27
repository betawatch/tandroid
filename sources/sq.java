// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class sq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static so6 b(Configuration configuration) {
        return so6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(so6 so6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(so6Var.a.a()));
    }

    public static void d(Configuration configuration, so6 so6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(so6Var.a.a()));
    }
}

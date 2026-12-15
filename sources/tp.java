// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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

    public static ji6 b(Configuration configuration) {
        return ji6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(ji6 ji6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(ji6Var.a.a()));
    }

    public static void d(Configuration configuration, ji6 ji6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(ji6Var.a.a()));
    }
}

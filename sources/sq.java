// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public static qo6 b(Configuration configuration) {
        return qo6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(qo6 qo6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(qo6Var.a.a()));
    }

    public static void d(Configuration configuration, qo6 qo6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(qo6Var.a.a()));
    }
}

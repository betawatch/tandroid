// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class up {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static qn6 b(Configuration configuration) {
        return qn6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(qn6 qn6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(qn6Var.a.a()));
    }

    public static void d(Configuration configuration, qn6 qn6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(qn6Var.a.a()));
    }
}

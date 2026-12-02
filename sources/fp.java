// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

    public static rf6 b(Configuration configuration) {
        return rf6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(rf6 rf6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(rf6Var.a.a()));
    }

    public static void d(Configuration configuration, rf6 rf6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(rf6Var.a.a()));
    }
}

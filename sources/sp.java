// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class sp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static mh6 b(Configuration configuration) {
        return mh6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(mh6 mh6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(mh6Var.a.a()));
    }

    public static void d(Configuration configuration, mh6 mh6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(mh6Var.a.a()));
    }
}

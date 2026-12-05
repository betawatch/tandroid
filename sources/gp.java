// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    public static cg6 b(Configuration configuration) {
        return cg6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(cg6 cg6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(cg6Var.a.a()));
    }

    public static void d(Configuration configuration, cg6 cg6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(cg6Var.a.a()));
    }
}

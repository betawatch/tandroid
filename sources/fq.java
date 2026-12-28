// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class fq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static mi6 b(Configuration configuration) {
        return mi6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(mi6 mi6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(mi6Var.a.a()));
    }

    public static void d(Configuration configuration, mi6 mi6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(mi6Var.a.a()));
    }
}

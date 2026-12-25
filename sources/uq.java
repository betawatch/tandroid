// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class uq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static wo6 b(Configuration configuration) {
        return wo6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(wo6 wo6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(wo6Var.a.a()));
    }

    public static void d(Configuration configuration, wo6 wo6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(wo6Var.a.a()));
    }
}

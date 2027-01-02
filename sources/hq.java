// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static od6 b(Configuration configuration) {
        return od6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(od6 od6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(od6Var.a.a()));
    }

    public static void d(Configuration configuration, od6 od6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(od6Var.a.a()));
    }
}

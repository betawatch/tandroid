// default package

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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

    public static zo6 b(Configuration configuration) {
        return zo6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(zo6 zo6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(zo6Var.a.a()));
    }

    public static void d(Configuration configuration, zo6 zo6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(zo6Var.a.a()));
    }
}

// default package

import android.icu.util.ULocale;
import android.os.Build;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodSubtype;
import java.util.Currency;
import java.util.LinkedHashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p63 {
    public final int a;
    public final c b;
    public boolean c;
    public ued d;
    public String e = "en";
    public String f;

    public p63(c cVar) {
        this.b = cVar;
        this.a = cVar.a;
        try {
            this.f = a.b.getSharedPreferences("gram_wallet", 0).getString("currency", g());
        } catch (Exception e) {
            tg4.e("[gram-wallet] failed to load currency prefs", e);
        }
        if (TextUtils.equals(g(), "USD")) {
            return;
        }
        f();
    }

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Currency currency = Currency.getInstance(new Locale("", str.toUpperCase(Locale.US)));
            if (currency != null) {
                linkedHashSet.add(currency.getCurrencyCode());
            }
        } catch (IllegalArgumentException unused) {
        }
    }

    public static void b(LinkedHashSet linkedHashSet, InputMethodSubtype inputMethodSubtype) {
        if (inputMethodSubtype == null || !"keyboard".equals(inputMethodSubtype.getMode())) {
            return;
        }
        String languageTag = Build.VERSION.SDK_INT >= 24 ? inputMethodSubtype.getLanguageTag() : null;
        if (TextUtils.isEmpty(languageTag)) {
            languageTag = inputMethodSubtype.getLocale();
        }
        if (TextUtils.isEmpty(languageTag)) {
            return;
        }
        c(linkedHashSet, Locale.forLanguageTag(languageTag.replace('_', '-')));
    }

    public static void c(LinkedHashSet linkedHashSet, Locale locale) {
        if (locale == null) {
            return;
        }
        String country = locale.getCountry();
        if (TextUtils.isEmpty(country) && Build.VERSION.SDK_INT >= 24) {
            country = ULocale.addLikelySubtags(ULocale.forLocale(locale)).getCountry();
        }
        a(linkedHashSet, country);
    }

    public static String d(String str, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            int charCount = Character.charCount(codePointAt) + i;
            if (Character.isLetter(codePointAt)) {
                return str.substring(0, i) + str.substring(i, charCount).toUpperCase(locale) + str.substring(charCount);
            }
            i = charCount;
        }
        return str;
    }

    public static uxb e() {
        uxb uxbVar = new uxb();
        uxbVar.currency = "USD";
        uxbVar.rate = 1.0d;
        uxbVar.title = ki6.M0(2131742590, null);
        uxbVar.symbol = "$";
        uxbVar.thousandsSeparator = ",";
        uxbVar.decimalSeparator = ".";
        uxbVar.symbolLeft = true;
        uxbVar.spaceBetween = false;
        uxbVar.dropZeros = false;
        uxbVar.exp = 2;
        return uxbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ued f() {
        Object[] objArr = 0;
        if (this.d != null) {
            Locale locale = ki6.D0().y;
            String language = (locale == null || TextUtils.isEmpty(locale.getLanguage())) ? "en" : locale.getLanguage();
            if (!TextUtils.equals(this.e, language)) {
                boolean equals = TextUtils.equals(language, "en");
                for (int i = 0; i < this.d.rates.size(); i++) {
                    uxb uxbVar = this.d.rates.get(i);
                    if (uxbVar != null) {
                        uxbVar.translatedTitle = null;
                        if (!equals && !TextUtils.isEmpty(uxbVar.currency)) {
                            try {
                                uxbVar.translatedTitle = d(Currency.getInstance(uxbVar.currency).getDisplayName(locale), locale);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                    }
                }
                this.e = language;
            }
        } else {
            if (this.c) {
                return null;
            }
            this.c = true;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(new wxd((byte) 4), new lc(objArr == true ? 1 : 0), new fa2(this, (byte) 16));
        }
        return this.d;
    }

    public final String g() {
        String str = this.f;
        return str == null ? "USD" : str;
    }

    public final double h() {
        String g = g();
        if (TextUtils.equals(g, "USD")) {
            return 1.0d;
        }
        if (this.d == null) {
            return 0.0d;
        }
        for (int i = 0; i < this.d.rates.size(); i++) {
            uxb uxbVar = this.d.rates.get(i);
            if (TextUtils.equals(uxbVar.currency, g)) {
                return uxbVar.rate;
            }
        }
        return 0.0d;
    }

    public final String i() {
        String g = g();
        ued f = f();
        if (f == null) {
            return "";
        }
        for (int i = 0; i < f.rates.size(); i++) {
            uxb uxbVar = f.rates.get(i);
            if (TextUtils.equals(uxbVar.currency, g)) {
                return TextUtils.isEmpty(uxbVar.translatedTitle) ? uxbVar.title : uxbVar.translatedTitle;
            }
        }
        return "";
    }

    public final uxb j() {
        String g = g();
        if (this.d == null) {
            if (TextUtils.equals(g, "USD")) {
                return e();
            }
            return null;
        }
        for (int i = 0; i < this.d.rates.size(); i++) {
            uxb uxbVar = this.d.rates.get(i);
            if (TextUtils.equals(uxbVar.currency, g)) {
                return uxbVar;
            }
        }
        return null;
    }
}

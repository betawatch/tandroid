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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b53 {
    public final int a;
    public final c b;
    public boolean c;
    public dqd d;
    public String e = "en";
    public String f;

    public b53(c cVar) {
        this.b = cVar;
        this.a = cVar.a;
        try {
            this.f = a.b.getSharedPreferences("gram_wallet", 0).getString("currency", g());
        } catch (Exception e) {
            qe4.e("[gram-wallet] failed to load currency prefs", e);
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

    public static mub e() {
        mub mubVar = new mub();
        mubVar.currency = "USD";
        mubVar.rate = 1.0d;
        mubVar.title = rf6.M0(2131742553, null);
        mubVar.symbol = "$";
        mubVar.thousandsSeparator = ",";
        mubVar.decimalSeparator = ".";
        mubVar.symbolLeft = true;
        mubVar.spaceBetween = false;
        mubVar.dropZeros = false;
        mubVar.exp = 2;
        return mubVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final dqd f() {
        Object[] objArr = 0;
        if (this.d != null) {
            Locale locale = rf6.D0().y;
            String language = (locale == null || TextUtils.isEmpty(locale.getLanguage())) ? "en" : locale.getLanguage();
            if (!TextUtils.equals(this.e, language)) {
                boolean equals = TextUtils.equals(language, "en");
                for (int i = 0; i < this.d.rates.size(); i++) {
                    mub mubVar = this.d.rates.get(i);
                    if (mubVar != null) {
                        mubVar.translatedTitle = null;
                        if (!equals && !TextUtils.isEmpty(mubVar.currency)) {
                            try {
                                mubVar.translatedTitle = d(Currency.getInstance(mubVar.currency).getDisplayName(locale), locale);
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
            ConnectionsManager.getInstance(this.a).sendRequestTyped(new e9e((byte) 5), new mc(objArr == true ? 1 : 0), new z82(this, (byte) 16));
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
            mub mubVar = this.d.rates.get(i);
            if (TextUtils.equals(mubVar.currency, g)) {
                return mubVar.rate;
            }
        }
        return 0.0d;
    }

    public final String i() {
        String g = g();
        dqd f = f();
        if (f == null) {
            return "";
        }
        for (int i = 0; i < f.rates.size(); i++) {
            mub mubVar = f.rates.get(i);
            if (TextUtils.equals(mubVar.currency, g)) {
                return TextUtils.isEmpty(mubVar.translatedTitle) ? mubVar.title : mubVar.translatedTitle;
            }
        }
        return "";
    }

    public final mub j() {
        String g = g();
        if (this.d == null) {
            if (TextUtils.equals(g, "USD")) {
                return e();
            }
            return null;
        }
        for (int i = 0; i < this.d.rates.size(); i++) {
            mub mubVar = this.d.rates.get(i);
            if (TextUtils.equals(mubVar.currency, g)) {
                return mubVar;
            }
        }
        return null;
    }
}

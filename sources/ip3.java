// default package

import android.content.Context;
import android.icu.util.ULocale;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class ip3 {
    public static final HashMap a = new HashMap();

    public static void a(LinkedHashMap linkedHashMap, Locale locale) {
        if (locale != null) {
            String language = locale.getLanguage();
            if (TextUtils.isEmpty(language) || "und".equals(language) || linkedHashMap.containsKey(language)) {
                return;
            }
            String country = locale.getCountry();
            if (TextUtils.isEmpty(country) && Build.VERSION.SDK_INT >= 24) {
                country = ULocale.addLikelySubtags(a3.a(language)).getCountry();
            }
            if (country == null) {
                country = "";
            }
            linkedHashMap.put(language, new Locale(language, country).toLanguageTag());
        }
    }

    public static void b(LinkedHashMap linkedHashMap, Context context) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null) {
                a(linkedHashMap, g(inputMethodManager.getCurrentInputMethodSubtype()));
                String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                    if (TextUtils.equals(inputMethodInfo.getId(), string)) {
                        Iterator<InputMethodSubtype> it = inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true).iterator();
                        while (it.hasNext()) {
                            a(linkedHashMap, g(it.next()));
                        }
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public static ArrayList c(Context context, long j) {
        ArrayList arrayList = (ArrayList) a.get(Long.valueOf(j));
        if (arrayList != null && !arrayList.isEmpty()) {
            return new ArrayList(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b(linkedHashMap, context);
        return new ArrayList(linkedHashMap.values());
    }

    public static ArrayList d(long j) {
        ArrayList arrayList = (ArrayList) a.get(Long.valueOf(j));
        return arrayList != null ? new ArrayList(arrayList) : new ArrayList();
    }

    public static ArrayList e(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b(linkedHashMap, context);
        return new ArrayList(linkedHashMap.values());
    }

    public static boolean f(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage());
    }

    public static Locale g(InputMethodSubtype inputMethodSubtype) {
        if (inputMethodSubtype == null || !"keyboard".equals(inputMethodSubtype.getMode())) {
            return null;
        }
        String languageTag = Build.VERSION.SDK_INT >= 24 ? inputMethodSubtype.getLanguageTag() : null;
        if (TextUtils.isEmpty(languageTag)) {
            String locale = inputMethodSubtype.getLocale();
            languageTag = locale == null ? null : locale.replace('_', '-');
        }
        if (TextUtils.isEmpty(languageTag)) {
            return null;
        }
        return Locale.forLanguageTag(languageTag);
    }
}

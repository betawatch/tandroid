// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uc6 {
    public static final uc6 b = a(new Locale[0]);
    public final wc6 a;

    public uc6(wc6 wc6Var) {
        this.a = wc6Var;
    }

    public static uc6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new uc6(new xc6(lh0.e(localeArr))) : new uc6(new vc6(localeArr));
    }

    public static uc6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = tc6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uc6) {
            return this.a.equals(((uc6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}

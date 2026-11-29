// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pd6 {
    public static final pd6 b = a(new Locale[0]);
    public final rd6 a;

    public pd6(rd6 rd6Var) {
        this.a = rd6Var;
    }

    public static pd6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new pd6(new sd6(li0.e(localeArr))) : new pd6(new qd6(localeArr));
    }

    public static pd6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = od6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pd6) {
            return this.a.equals(((pd6) obj).a);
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

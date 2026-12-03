// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qf6 {
    public static final qf6 b = a(new Locale[0]);
    public final sf6 a;

    public qf6(sf6 sf6Var) {
        this.a = sf6Var;
    }

    public static qf6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new qf6(new tf6(ii0.e(localeArr))) : new qf6(new rf6(localeArr));
    }

    public static qf6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = pf6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qf6) {
            return this.a.equals(((qf6) obj).a);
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

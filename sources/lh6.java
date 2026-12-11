// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lh6 {
    public static final lh6 b = a(new Locale[0]);
    public final nh6 a;

    public lh6(nh6 nh6Var) {
        this.a = nh6Var;
    }

    public static lh6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new lh6(new oh6(ui0.e(localeArr))) : new lh6(new mh6(localeArr));
    }

    public static lh6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = kh6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lh6) {
            return this.a.equals(((lh6) obj).a);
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

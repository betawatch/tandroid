// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class so6 {
    public static final so6 b = a(new Locale[0]);
    public final uo6 a;

    public so6(uo6 uo6Var) {
        this.a = uo6Var;
    }

    public static so6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new so6(new vo6(dk0.e(localeArr))) : new so6(new to6(localeArr));
    }

    public static so6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = ro6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof so6) {
            return this.a.equals(((so6) obj).a);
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

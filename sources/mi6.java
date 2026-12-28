// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mi6 {
    public static final mi6 b = a(new Locale[0]);
    public final oi6 a;

    public mi6(oi6 oi6Var) {
        this.a = oi6Var;
    }

    public static mi6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new mi6(new pi6(kj0.e(localeArr))) : new mi6(new ni6(localeArr));
    }

    public static mi6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = li6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mi6) {
            return this.a.equals(((mi6) obj).a);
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

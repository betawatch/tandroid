// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mh6 {
    public static final mh6 b = a(new Locale[0]);
    public final oh6 a;

    public mh6(oh6 oh6Var) {
        this.a = oh6Var;
    }

    public static mh6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new mh6(new ph6(ti0.e(localeArr))) : new mh6(new nh6(localeArr));
    }

    public static mh6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = lh6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mh6) {
            return this.a.equals(((mh6) obj).a);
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

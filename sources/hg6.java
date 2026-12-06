// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hg6 {
    public static final hg6 b = a(new Locale[0]);
    public final jg6 a;

    public hg6(jg6 jg6Var) {
        this.a = jg6Var;
    }

    public static hg6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new hg6(new kg6(oi0.e(localeArr))) : new hg6(new ig6(localeArr));
    }

    public static hg6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = gg6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hg6) {
            return this.a.equals(((hg6) obj).a);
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

// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hj6 {
    public static final hj6 b = a(new Locale[0]);
    public final jj6 a;

    public hj6(jj6 jj6Var) {
        this.a = jj6Var;
    }

    public static hj6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new hj6(new kj6(kj0.e(localeArr))) : new hj6(new ij6(localeArr));
    }

    public static hj6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = gj6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hj6) {
            return this.a.equals(((hj6) obj).a);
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

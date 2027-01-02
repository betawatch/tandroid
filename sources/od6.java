// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class od6 {
    public static final od6 b = a(new Locale[0]);
    public final qd6 a;

    public od6(qd6 qd6Var) {
        this.a = qd6Var;
    }

    public static od6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new od6(new rd6(dj0.g(localeArr))) : new od6(new pd6(localeArr));
    }

    public static od6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = nd6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof od6) {
            return this.a.equals(((od6) obj).a);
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

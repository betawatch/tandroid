// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rf6 {
    public static final rf6 b = a(new Locale[0]);
    public final tf6 a;

    public rf6(tf6 tf6Var) {
        this.a = tf6Var;
    }

    public static rf6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new rf6(new uf6(ii0.e(localeArr))) : new rf6(new sf6(localeArr));
    }

    public static rf6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = qf6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rf6) {
            return this.a.equals(((rf6) obj).a);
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

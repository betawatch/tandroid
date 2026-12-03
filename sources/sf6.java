// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class sf6 {
    public static final sf6 b = a(new Locale[0]);
    public final uf6 a;

    public sf6(uf6 uf6Var) {
        this.a = uf6Var;
    }

    public static sf6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new sf6(new vf6(ji0.e(localeArr))) : new sf6(new tf6(localeArr));
    }

    public static sf6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = rf6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sf6) {
            return this.a.equals(((sf6) obj).a);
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

// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qo6 {
    public static final qo6 b = a(new Locale[0]);
    public final so6 a;

    public qo6(so6 so6Var) {
        this.a = so6Var;
    }

    public static qo6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new qo6(new to6(dk0.e(localeArr))) : new qo6(new ro6(localeArr));
    }

    public static qo6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = po6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qo6) {
            return this.a.equals(((qo6) obj).a);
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

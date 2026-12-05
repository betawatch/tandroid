// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cg6 {
    public static final cg6 b = a(new Locale[0]);
    public final eg6 a;

    public cg6(eg6 eg6Var) {
        this.a = eg6Var;
    }

    public static cg6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new cg6(new fg6(ji0.e(localeArr))) : new cg6(new dg6(localeArr));
    }

    public static cg6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = bg6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cg6) {
            return this.a.equals(((cg6) obj).a);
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

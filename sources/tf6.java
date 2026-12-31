// default package

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tf6 {
    public static final tf6 b = a(new Locale[0]);
    public final vf6 a;

    public tf6(vf6 vf6Var) {
        this.a = vf6Var;
    }

    public static tf6 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new tf6(new wf6(ej0.e(localeArr))) : new tf6(new uf6(localeArr));
    }

    public static tf6 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = sf6.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tf6) {
            return this.a.equals(((tf6) obj).a);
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

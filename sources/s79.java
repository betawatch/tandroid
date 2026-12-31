// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class s79 {
    public static final String a;

    static {
        String str = pjf.a;
        a = "0";
    }

    public static s79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = gj5.d;
            a7i.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(gj5.d, false) ? new gj5(bundle.getBoolean(gj5.e, false)) : new gj5();
        }
        if (i == 1) {
            String str3 = dc8.c;
            a7i.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(dc8.c, -1.0f);
            return f == -1.0f ? new dc8() : new dc8(f);
        }
        if (i == 2) {
            String str4 = hya.d;
            a7i.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(hya.d, 5);
            float f2 = bundle.getFloat(hya.e, -1.0f);
            return f2 == -1.0f ? new hya(i2) : new hya(i2, f2);
        }
        if (i != 3) {
            qf6.j(loa.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = fye.d;
        a7i.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(fye.d, false) ? new fye(bundle.getBoolean(fye.e, false)) : new fye();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

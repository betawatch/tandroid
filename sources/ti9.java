// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ti9 {
    public static final String a;

    static {
        String str = ovc.a;
        a = "0";
    }

    public static ti9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = zq5.d;
            nif.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(zq5.d, false) ? new zq5(bundle.getBoolean(zq5.e, false)) : new zq5();
        }
        if (i == 1) {
            String str3 = dm8.c;
            nif.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(dm8.c, -1.0f);
            return f == -1.0f ? new dm8() : new dm8(f);
        }
        if (i == 2) {
            String str4 = xcb.d;
            nif.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(xcb.d, 5);
            float f2 = bundle.getFloat(xcb.e, -1.0f);
            return f2 == -1.0f ? new xcb(i2) : new xcb(i2, f2);
        }
        if (i != 3) {
            nn6.k(le9.l(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = aac.d;
        nif.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(aac.d, false) ? new aac(bundle.getBoolean(aac.e, false)) : new aac();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

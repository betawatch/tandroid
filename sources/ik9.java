// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ik9 {
    public static final String a;

    static {
        String str = ghe.a;
        a = "0";
    }

    public static ik9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = xr5.d;
            i4h.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(xr5.d, false) ? new xr5(bundle.getBoolean(xr5.e, false)) : new xr5();
        }
        if (i == 1) {
            String str3 = ln8.c;
            i4h.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(ln8.c, -1.0f);
            return f == -1.0f ? new ln8() : new ln8(f);
        }
        if (i == 2) {
            String str4 = oeb.d;
            i4h.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(oeb.d, 5);
            float f2 = bundle.getFloat(oeb.e, -1.0f);
            return f2 == -1.0f ? new oeb(i2) : new oeb(i2, f2);
        }
        if (i != 3) {
            po6.j(ayb.i(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = gvd.d;
        i4h.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(gvd.d, false) ? new gvd(bundle.getBoolean(gvd.e, false)) : new gvd();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class b89 {
    public static final String a;

    static {
        String str = gic.a;
        a = "0";
    }

    public static b89 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = oj5.d;
            v2f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(oj5.d, false) ? new oj5(bundle.getBoolean(oj5.e, false)) : new oj5();
        }
        if (i == 1) {
            String str3 = tb8.c;
            v2f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(tb8.c, -1.0f);
            return f == -1.0f ? new tb8() : new tb8(f);
        }
        if (i == 2) {
            String str4 = x0b.d;
            v2f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(x0b.d, 5);
            float f2 = bundle.getFloat(x0b.e, -1.0f);
            return f2 == -1.0f ? new x0b(i2) : new x0b(i2, f2);
        }
        if (i != 3) {
            nf6.i(cn9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = gxb.d;
        v2f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(gxb.d, false) ? new gxb(bundle.getBoolean(gxb.e, false)) : new gxb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

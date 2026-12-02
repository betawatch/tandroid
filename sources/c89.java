// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class c89 {
    public static final String a;

    static {
        String str = hic.a;
        a = "0";
    }

    public static c89 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = pj5.d;
            w2f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(pj5.d, false) ? new pj5(bundle.getBoolean(pj5.e, false)) : new pj5();
        }
        if (i == 1) {
            String str3 = ub8.c;
            w2f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(ub8.c, -1.0f);
            return f == -1.0f ? new ub8() : new ub8(f);
        }
        if (i == 2) {
            String str4 = y0b.d;
            w2f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(y0b.d, 5);
            float f2 = bundle.getFloat(y0b.e, -1.0f);
            return f2 == -1.0f ? new y0b(i2) : new y0b(i2, f2);
        }
        if (i != 3) {
            of6.i(dn9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = hxb.d;
        w2f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(hxb.d, false) ? new hxb(bundle.getBoolean(hxb.e, false)) : new hxb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

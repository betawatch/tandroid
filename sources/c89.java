// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            String str2 = qj5.d;
            v2f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(qj5.d, false) ? new qj5(bundle.getBoolean(qj5.e, false)) : new qj5();
        }
        if (i == 1) {
            String str3 = ub8.c;
            v2f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(ub8.c, -1.0f);
            return f == -1.0f ? new ub8() : new ub8(f);
        }
        if (i == 2) {
            String str4 = y0b.d;
            v2f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(y0b.d, 5);
            float f2 = bundle.getFloat(y0b.e, -1.0f);
            return f2 == -1.0f ? new y0b(i2) : new y0b(i2, f2);
        }
        if (i != 3) {
            pf6.i(ep9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = gxb.d;
        v2f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(gxb.d, false) ? new gxb(bundle.getBoolean(gxb.e, false)) : new gxb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

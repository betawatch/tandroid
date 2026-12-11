// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class qa9 {
    public static final String a;

    static {
        String str = nkc.a;
        a = "0";
    }

    public static qa9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = hl5.d;
            g5f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(hl5.d, false) ? new hl5(bundle.getBoolean(hl5.e, false)) : new hl5();
        }
        if (i == 1) {
            String str3 = fe8.c;
            g5f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(fe8.c, -1.0f);
            return f == -1.0f ? new fe8() : new fe8(f);
        }
        if (i == 2) {
            String str4 = l3b.d;
            g5f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(l3b.d, 5);
            float f2 = bundle.getFloat(l3b.e, -1.0f);
            return f2 == -1.0f ? new l3b(i2) : new l3b(i2, f2);
        }
        if (i != 3) {
            ih6.i(gp9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = tzb.d;
        g5f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(tzb.d, false) ? new tzb(bundle.getBoolean(tzb.e, false)) : new tzb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class h59 {
    public static final String a;

    static {
        String str = ifc.a;
        a = "0";
    }

    public static h59 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = oh5.d;
            kze.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(oh5.d, false) ? new oh5(bundle.getBoolean(oh5.e, false)) : new oh5();
        }
        if (i == 1) {
            String str3 = d98.c;
            kze.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(d98.c, -1.0f);
            return f == -1.0f ? new d98() : new d98(f);
        }
        if (i == 2) {
            String str4 = aya.d;
            kze.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(aya.d, 5);
            float f2 = bundle.getFloat(aya.e, -1.0f);
            return f2 == -1.0f ? new aya(i2) : new aya(i2, f2);
        }
        if (i != 3) {
            no5.i(mk9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = mub.d;
        kze.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(mub.d, false) ? new mub(bundle.getBoolean(mub.e, false)) : new mub();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

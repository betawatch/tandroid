// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class td9 {
    public static final String a;

    static {
        String str = spc.a;
        a = "0";
    }

    public static td9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = sm5.d;
            uaf.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(sm5.d, false) ? new sm5(bundle.getBoolean(sm5.e, false)) : new sm5();
        }
        if (i == 1) {
            String str3 = bh8.c;
            uaf.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(bh8.c, -1.0f);
            return f == -1.0f ? new bh8() : new bh8(f);
        }
        if (i == 2) {
            String str4 = w6b.d;
            uaf.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(w6b.d, 5);
            float f2 = bundle.getFloat(w6b.e, -1.0f);
            return f2 == -1.0f ? new w6b(i2) : new w6b(i2, f2);
        }
        if (i != 3) {
            vi6.i(nu9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = f4c.d;
        uaf.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(f4c.d, false) ? new f4c(bundle.getBoolean(f4c.e, false)) : new f4c();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class u99 {
    public static final String a;

    static {
        String str = dkc.a;
        a = "0";
    }

    public static u99 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = ek5.d;
            u4f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(ek5.d, false) ? new ek5(bundle.getBoolean(ek5.e, false)) : new ek5();
        }
        if (i == 1) {
            String str3 = jd8.c;
            u4f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(jd8.c, -1.0f);
            return f == -1.0f ? new jd8() : new jd8(f);
        }
        if (i == 2) {
            String str4 = u2b.d;
            u4f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(u2b.d, 5);
            float f2 = bundle.getFloat(u2b.e, -1.0f);
            return f2 == -1.0f ? new u2b(i2) : new u2b(i2, f2);
        }
        if (i != 3) {
            eg6.i(to9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = ezb.d;
        u4f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(ezb.d, false) ? new ezb(bundle.getBoolean(ezb.e, false)) : new ezb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

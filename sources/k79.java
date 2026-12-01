// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class k79 {
    public static final String a;

    static {
        String str = mhc.a;
        a = "0";
    }

    public static k79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = ui5.d;
            y1f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(ui5.d, false) ? new ui5(bundle.getBoolean(ui5.e, false)) : new ui5();
        }
        if (i == 1) {
            String str3 = eb8.c;
            y1f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(eb8.c, -1.0f);
            return f == -1.0f ? new eb8() : new eb8(f);
        }
        if (i == 2) {
            String str4 = f0b.d;
            y1f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(f0b.d, 5);
            float f2 = bundle.getFloat(f0b.e, -1.0f);
            return f2 == -1.0f ? new f0b(i2) : new f0b(i2, f2);
        }
        if (i != 3) {
            te6.i(nm9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = owb.d;
        y1f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(owb.d, false) ? new owb(bundle.getBoolean(owb.e, false)) : new owb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

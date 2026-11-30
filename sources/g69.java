// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class g69 {
    public static final String a;

    static {
        String str = egc.a;
        a = "0";
    }

    public static g69 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = xh5.d;
            u0f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(xh5.d, false) ? new xh5(bundle.getBoolean(xh5.e, false)) : new xh5();
        }
        if (i == 1) {
            String str3 = z98.c;
            u0f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(z98.c, -1.0f);
            return f == -1.0f ? new z98() : new z98(f);
        }
        if (i == 2) {
            String str4 = aza.d;
            u0f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(aza.d, 5);
            float f2 = bundle.getFloat(aza.e, -1.0f);
            return f2 == -1.0f ? new aza(i2) : new aza(i2, f2);
        }
        if (i != 3) {
            wd6.i(jl9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = hvb.d;
        u0f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(hvb.d, false) ? new hvb(bundle.getBoolean(hvb.e, false)) : new hvb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

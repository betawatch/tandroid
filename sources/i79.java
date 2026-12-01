// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class i79 {
    public static final String a;

    static {
        String str = jhc.a;
        a = "0";
    }

    public static i79 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = vi5.d;
            x1f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(vi5.d, false) ? new vi5(bundle.getBoolean(vi5.e, false)) : new vi5();
        }
        if (i == 1) {
            String str3 = db8.c;
            x1f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(db8.c, -1.0f);
            return f == -1.0f ? new db8() : new db8(f);
        }
        if (i == 2) {
            String str4 = e0b.d;
            x1f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(e0b.d, 5);
            float f2 = bundle.getFloat(e0b.e, -1.0f);
            return f2 == -1.0f ? new e0b(i2) : new e0b(i2, f2);
        }
        if (i != 3) {
            ue6.j(mm9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = mwb.d;
        x1f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(mwb.d, false) ? new mwb(bundle.getBoolean(mwb.e, false)) : new mwb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ij9 {
    public static final String a;

    static {
        String str = ufe.a;
        a = "0";
    }

    public static ij9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = vr5.d;
            v2h.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(vr5.d, false) ? new vr5(bundle.getBoolean(vr5.e, false)) : new vr5();
        }
        if (i == 1) {
            String str3 = lm8.c;
            v2h.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(lm8.c, -1.0f);
            return f == -1.0f ? new lm8() : new lm8(f);
        }
        if (i == 2) {
            String str4 = pdb.d;
            v2h.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(pdb.d, 5);
            float f2 = bundle.getFloat(pdb.e, -1.0f);
            return f2 == -1.0f ? new pdb(i2) : new pdb(i2, f2);
        }
        if (i != 3) {
            no6.j(uwb.i(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = wtd.d;
        v2h.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(wtd.d, false) ? new wtd(bundle.getBoolean(wtd.e, false)) : new wtd();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

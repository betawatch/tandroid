// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class nj9 {
    public static final String a;

    static {
        String str = swc.a;
        a = "0";
    }

    public static nj9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = cs5.d;
            tjf.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(cs5.d, false) ? new cs5(bundle.getBoolean(cs5.e, false)) : new cs5();
        }
        if (i == 1) {
            String str3 = pm8.c;
            tjf.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(pm8.c, -1.0f);
            return f == -1.0f ? new pm8() : new pm8(f);
        }
        if (i == 2) {
            String str4 = vdb.d;
            tjf.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(vdb.d, 5);
            float f2 = bundle.getFloat(vdb.e, -1.0f);
            return f2 == -1.0f ? new vdb(i2) : new vdb(i2, f2);
        }
        if (i != 3) {
            to6.k(bxb.i(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = uac.d;
        tjf.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(uac.d, false) ? new uac(bundle.getBoolean(uac.e, false)) : new uac();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

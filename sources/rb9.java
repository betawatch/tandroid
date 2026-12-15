// default package

import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rb9 {
    public static final String a;

    static {
        String str = gmc.a;
        a = "0";
    }

    public static rb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = cm5.d;
            a7f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(cm5.d, false) ? new cm5(bundle.getBoolean(cm5.e, false)) : new cm5();
        }
        if (i == 1) {
            String str3 = hf8.c;
            a7f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(hf8.c, -1.0f);
            return f == -1.0f ? new hf8() : new hf8(f);
        }
        if (i == 2) {
            String str4 = x4b.d;
            a7f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(x4b.d, 5);
            float f2 = bundle.getFloat(x4b.e, -1.0f);
            return f2 == -1.0f ? new x4b(i2) : new x4b(i2, f2);
        }
        if (i != 3) {
            ei6.j(ms9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = k1c.d;
        a7f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(k1c.d, false) ? new k1c(bundle.getBoolean(k1c.e, false)) : new k1c();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

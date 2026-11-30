// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class a59 {
    public static final String a;

    static {
        String str = xec.a;
        a = "0";
    }

    public static a59 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = tg5.d;
            yye.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(tg5.d, false) ? new tg5(bundle.getBoolean(tg5.e, false)) : new tg5();
        }
        if (i == 1) {
            String str3 = s88.c;
            yye.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(s88.c, -1.0f);
            return f == -1.0f ? new s88() : new s88(f);
        }
        if (i == 2) {
            String str4 = txa.d;
            yye.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(txa.d, 5);
            float f2 = bundle.getFloat(txa.e, -1.0f);
            return f2 == -1.0f ? new txa(i2) : new txa(i2, f2);
        }
        if (i != 3) {
            kr5.i(ck9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = aub.d;
        yye.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(aub.d, false) ? new aub(bundle.getBoolean(aub.e, false)) : new aub();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

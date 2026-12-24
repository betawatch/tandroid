// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ok9 {
    public static final String a;

    static {
        String str = ayc.a;
        a = "0";
    }

    public static ok9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = gs5.d;
            alf.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(gs5.d, false) ? new gs5(bundle.getBoolean(gs5.e, false)) : new gs5();
        }
        if (i == 1) {
            String str3 = pn8.c;
            alf.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(pn8.c, -1.0f);
            return f == -1.0f ? new pn8() : new pn8(f);
        }
        if (i == 2) {
            String str4 = ueb.d;
            alf.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(ueb.d, 5);
            float f2 = bundle.getFloat(ueb.e, -1.0f);
            return f2 == -1.0f ? new ueb(i2) : new ueb(i2, f2);
        }
        if (i != 3) {
            wo6.j(dg9.m(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = ccc.d;
        alf.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(ccc.d, false) ? new ccc(bundle.getBoolean(ccc.e, false)) : new ccc();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

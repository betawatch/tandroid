// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nz6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = pmc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static nz6 a(Bundle bundle) {
        Bundle o = pmc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        nz6 nz6Var = new nz6();
        new Bundle(o);
        return nz6Var;
    }
}

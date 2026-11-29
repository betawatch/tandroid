// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fv6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ifc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static fv6 a(Bundle bundle) {
        Bundle o = ifc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        fv6 fv6Var = new fv6();
        new Bundle(o);
        return fv6Var;
    }
}

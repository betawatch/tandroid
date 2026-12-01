// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lw6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = jhc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static lw6 a(Bundle bundle) {
        Bundle o = jhc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        lw6 lw6Var = new lw6();
        new Bundle(o);
        return lw6Var;
    }
}

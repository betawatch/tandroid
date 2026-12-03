// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dx6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = gic.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static dx6 a(Bundle bundle) {
        Bundle o = gic.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        dx6 dx6Var = new dx6();
        new Bundle(o);
        return dx6Var;
    }
}

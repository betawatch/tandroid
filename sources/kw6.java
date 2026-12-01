// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kw6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = mhc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static kw6 a(Bundle bundle) {
        Bundle o = mhc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        kw6 kw6Var = new kw6();
        new Bundle(o);
        return kw6Var;
    }
}

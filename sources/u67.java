// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u67 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ayc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static u67 a(Bundle bundle) {
        Bundle p = ayc.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        u67 u67Var = new u67();
        new Bundle(p);
        return u67Var;
    }
}

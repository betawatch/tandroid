// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nv6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = egc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static nv6 a(Bundle bundle) {
        Bundle o = egc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        nv6 nv6Var = new nv6();
        new Bundle(o);
        return nv6Var;
    }
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oy6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = nkc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static oy6 a(Bundle bundle) {
        Bundle o = nkc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        oy6 oy6Var = new oy6();
        new Bundle(o);
        return oy6Var;
    }
}

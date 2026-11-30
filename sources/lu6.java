// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lu6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = xec.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static lu6 a(Bundle bundle) {
        Bundle o = xec.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        lu6 lu6Var = new lu6();
        new Bundle(o);
        return lu6Var;
    }
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i57 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ovc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static i57 a(Bundle bundle) {
        Bundle p = ovc.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        i57 i57Var = new i57();
        new Bundle(p);
        return i57Var;
    }
}

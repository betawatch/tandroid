// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pz6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = smc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static pz6 a(Bundle bundle) {
        Bundle o = smc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        pz6 pz6Var = new pz6();
        new Bundle(o);
        return pz6Var;
    }
}

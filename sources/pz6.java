// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pz6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = t7f.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static pz6 a(Bundle bundle) {
        Bundle p = t7f.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        pz6 pz6Var = new pz6();
        new Bundle(p);
        return pz6Var;
    }
}

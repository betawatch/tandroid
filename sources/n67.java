// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n67 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ghe.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static n67 a(Bundle bundle) {
        Bundle p = ghe.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        n67 n67Var = new n67();
        new Bundle(p);
        return n67Var;
    }
}

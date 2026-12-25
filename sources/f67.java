// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f67 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = swc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static f67 a(Bundle bundle) {
        Bundle p = swc.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        f67 f67Var = new f67();
        new Bundle(p);
        return f67Var;
    }
}

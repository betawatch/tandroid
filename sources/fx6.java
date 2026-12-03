// default package

import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fx6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = hic.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static fx6 a(Bundle bundle) {
        Bundle o = hic.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        fx6 fx6Var = new fx6();
        new Bundle(o);
        return fx6Var;
    }
}

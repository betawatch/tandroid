// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ex6 {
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

    public static ex6 a(Bundle bundle) {
        Bundle o = hic.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        ex6 ex6Var = new ex6();
        new Bundle(o);
        return ex6Var;
    }
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

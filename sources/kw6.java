// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class kw6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = mhc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static kw6 a(Bundle bundle) {
        Bundle o = mhc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        kw6 kw6Var = new kw6();
        new Bundle(o);
        return kw6Var;
    }
}

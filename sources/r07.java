// default package

import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class r07 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = spc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static r07 a(Bundle bundle) {
        Bundle o = spc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        r07 r07Var = new r07();
        new Bundle(o);
        return r07Var;
    }
}

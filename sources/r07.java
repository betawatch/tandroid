// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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

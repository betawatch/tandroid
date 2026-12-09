// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class az6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = wkc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static az6 a(Bundle bundle) {
        Bundle o = wkc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        az6 az6Var = new az6();
        new Bundle(o);
        return az6Var;
    }
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class px6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = wjc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static px6 a(Bundle bundle) {
        Bundle o = wjc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        px6 px6Var = new px6();
        new Bundle(o);
        return px6Var;
    }
}

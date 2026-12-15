// default package

import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jz6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = gmc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static jz6 a(Bundle bundle) {
        Bundle o = gmc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        jz6 jz6Var = new jz6();
        new Bundle(o);
        return jz6Var;
    }
}

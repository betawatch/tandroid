// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mz6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = nmc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static mz6 a(Bundle bundle) {
        Bundle o = nmc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        mz6 mz6Var = new mz6();
        new Bundle(o);
        return mz6Var;
    }
}

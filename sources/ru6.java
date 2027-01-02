// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ru6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ojf.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static ru6 a(Bundle bundle) {
        Bundle p = ojf.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        ru6 ru6Var = new ru6();
        new Bundle(p);
        return ru6Var;
    }
}

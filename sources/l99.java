// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class l99 {
    public static final String a;

    static {
        String str = wjc.a;
        a = "0";
    }

    public static l99 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = yj5.d;
            q4f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(yj5.d, false) ? new yj5(bundle.getBoolean(yj5.e, false)) : new yj5();
        }
        if (i == 1) {
            String str3 = cd8.c;
            q4f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(cd8.c, -1.0f);
            return f == -1.0f ? new cd8() : new cd8(f);
        }
        if (i == 2) {
            String str4 = l2b.d;
            q4f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(l2b.d, 5);
            float f2 = bundle.getFloat(l2b.e, -1.0f);
            return f2 == -1.0f ? new l2b(i2) : new l2b(i2, f2);
        }
        if (i != 3) {
            zf6.i(io9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = xyb.d;
        q4f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(xyb.d, false) ? new xyb(bundle.getBoolean(xyb.e, false)) : new xyb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class hb9 {
    public static final String a;

    static {
        String str = t7f.a;
        a = "0";
    }

    public static hb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = im5.d;
            evh.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(im5.d, false) ? new im5(bundle.getBoolean(im5.e, false)) : new im5();
        }
        if (i == 1) {
            String str3 = hf8.c;
            evh.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(hf8.c, -1.0f);
            return f == -1.0f ? new hf8() : new hf8(f);
        }
        if (i == 2) {
            String str4 = k3b.d;
            evh.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(k3b.d, 5);
            float f2 = bundle.getFloat(k3b.e, -1.0f);
            return f2 == -1.0f ? new k3b(i2) : new k3b(i2, f2);
        }
        if (i != 3) {
            ji6.l(emb.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = lme.d;
        evh.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(lme.d, false) ? new lme(bundle.getBoolean(lme.e, false)) : new lme();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

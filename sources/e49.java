// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class e49 {
    public static final String a;

    static {
        String str = ojf.a;
        a = "0";
    }

    public static e49 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = kh5.d;
            d7i.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(kh5.d, false) ? new kh5(bundle.getBoolean(kh5.e, false)) : new kh5();
        }
        if (i == 1) {
            String str3 = l98.c;
            d7i.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(l98.c, -1.0f);
            return f == -1.0f ? new l98() : new l98(f);
        }
        if (i == 2) {
            String str4 = jta.d;
            d7i.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(jta.d, 5);
            float f2 = bundle.getFloat(jta.e, -1.0f);
            return f2 == -1.0f ? new jta(i2) : new jta(i2, f2);
        }
        if (i != 3) {
            ld6.l(dja.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = jye.d;
        d7i.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(jye.d, false) ? new jye(bundle.getBoolean(jye.e, false)) : new jye();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

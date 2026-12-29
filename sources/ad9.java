// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ad9 {
    public static final String a;

    static {
        String str = lbf.a;
        a = "0";
    }

    public static ad9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = km5.d;
            wyh.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(km5.d, false) ? new km5(bundle.getBoolean(km5.e, false)) : new km5();
        }
        if (i == 1) {
            String str3 = zg8.c;
            wyh.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(zg8.c, -1.0f);
            return f == -1.0f ? new zg8() : new zg8(f);
        }
        if (i == 2) {
            String str4 = d5b.d;
            wyh.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(d5b.d, 5);
            float f2 = bundle.getFloat(d5b.e, -1.0f);
            return f2 == -1.0f ? new d5b(i2) : new d5b(i2, f2);
        }
        if (i != 3) {
            ej6.j(mob.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = jpe.d;
        wyh.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(jpe.d, false) ? new jpe(bundle.getBoolean(jpe.e, false)) : new jpe();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

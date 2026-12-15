// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ub9 {
    public static final String a;

    static {
        String str = nmc.a;
        a = "0";
    }

    public static ub9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = em5.d;
            k7f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(em5.d, false) ? new em5(bundle.getBoolean(em5.e, false)) : new em5();
        }
        if (i == 1) {
            String str3 = kf8.c;
            k7f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(kf8.c, -1.0f);
            return f == -1.0f ? new kf8() : new kf8(f);
        }
        if (i == 2) {
            String str4 = a5b.d;
            k7f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(a5b.d, 5);
            float f2 = bundle.getFloat(a5b.e, -1.0f);
            return f2 == -1.0f ? new a5b(i2) : new a5b(i2, f2);
        }
        if (i != 3) {
            gi6.j(ps9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = r1c.d;
        k7f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(r1c.d, false) ? new r1c(bundle.getBoolean(r1c.e, false)) : new r1c();
    }

    public abstract boolean b();

    public abstract Bundle c();
}

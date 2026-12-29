// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d5b extends ad9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = lbf.a;
        d = "1";
        e = "2";
    }

    public d5b(int i, float f) {
        boolean z = false;
        wyh.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        wyh.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // ad9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // ad9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ad9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d5b)) {
            return false;
        }
        d5b d5bVar = (d5b) obj;
        return this.b == d5bVar.b && this.c == d5bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public d5b(int i) {
        wyh.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f0b extends k79 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = mhc.a;
        d = "1";
        e = "2";
    }

    public f0b(int i, float f) {
        boolean z = false;
        y1f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        y1f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // k79
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // k79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(k79.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f0b)) {
            return false;
        }
        f0b f0bVar = (f0b) obj;
        return this.b == f0bVar.b && this.c == f0bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public f0b(int i) {
        y1f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

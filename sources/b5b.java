// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b5b extends vb9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = pmc.a;
        d = "1";
        e = "2";
    }

    public b5b(int i, float f) {
        boolean z = false;
        m7f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        m7f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // vb9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // vb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(vb9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b5b)) {
            return false;
        }
        b5b b5bVar = (b5b) obj;
        return this.b == b5bVar.b && this.c == b5bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public b5b(int i) {
        m7f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

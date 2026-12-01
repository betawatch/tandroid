// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e0b extends i79 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = jhc.a;
        d = "1";
        e = "2";
    }

    public e0b(int i, float f) {
        boolean z = false;
        x1f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        x1f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // i79
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // i79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(i79.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e0b)) {
            return false;
        }
        e0b e0bVar = (e0b) obj;
        return this.b == e0bVar.b && this.c == e0bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public e0b(int i) {
        x1f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

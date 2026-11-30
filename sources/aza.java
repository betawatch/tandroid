// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class aza extends g69 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = egc.a;
        d = "1";
        e = "2";
    }

    public aza(int i, float f) {
        boolean z = false;
        u0f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        u0f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // g69
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // g69
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(g69.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aza)) {
            return false;
        }
        aza azaVar = (aza) obj;
        return this.b == azaVar.b && this.c == azaVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public aza(int i) {
        u0f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

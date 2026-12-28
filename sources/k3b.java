// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k3b extends hb9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = t7f.a;
        d = "1";
        e = "2";
    }

    public k3b(int i, float f) {
        boolean z = false;
        evh.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        evh.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // hb9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // hb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(hb9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k3b)) {
            return false;
        }
        k3b k3bVar = (k3b) obj;
        return this.b == k3bVar.b && this.c == k3bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public k3b(int i) {
        evh.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

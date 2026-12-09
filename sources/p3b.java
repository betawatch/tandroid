// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p3b extends za9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = wkc.a;
        d = "1";
        e = "2";
    }

    public p3b(int i, float f) {
        boolean z = false;
        p5f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        p5f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // za9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // za9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(za9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p3b)) {
            return false;
        }
        p3b p3bVar = (p3b) obj;
        return this.b == p3bVar.b && this.c == p3bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public p3b(int i) {
        p5f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

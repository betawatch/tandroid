// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oeb extends ik9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ghe.a;
        d = "1";
        e = "2";
    }

    public oeb(int i, float f) {
        boolean z = false;
        i4h.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        i4h.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // ik9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // ik9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ik9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oeb)) {
            return false;
        }
        oeb oebVar = (oeb) obj;
        return this.b == oebVar.b && this.c == oebVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public oeb(int i) {
        i4h.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

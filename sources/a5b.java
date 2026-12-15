// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a5b extends ub9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = nmc.a;
        d = "1";
        e = "2";
    }

    public a5b(int i, float f) {
        boolean z = false;
        k7f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        k7f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // ub9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // ub9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ub9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a5b)) {
            return false;
        }
        a5b a5bVar = (a5b) obj;
        return this.b == a5bVar.b && this.c == a5bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public a5b(int i) {
        k7f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

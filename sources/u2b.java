// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u2b extends u99 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = dkc.a;
        d = "1";
        e = "2";
    }

    public u2b(int i, float f) {
        boolean z = false;
        u4f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        u4f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // u99
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // u99
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(u99.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u2b)) {
            return false;
        }
        u2b u2bVar = (u2b) obj;
        return this.b == u2bVar.b && this.c == u2bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public u2b(int i) {
        u4f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

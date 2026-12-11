// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l3b extends qa9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = nkc.a;
        d = "1";
        e = "2";
    }

    public l3b(int i, float f) {
        boolean z = false;
        g5f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        g5f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // qa9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // qa9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(qa9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l3b)) {
            return false;
        }
        l3b l3bVar = (l3b) obj;
        return this.b == l3bVar.b && this.c == l3bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public l3b(int i) {
        g5f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

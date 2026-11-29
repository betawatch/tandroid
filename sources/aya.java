// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class aya extends h59 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ifc.a;
        d = "1";
        e = "2";
    }

    public aya(int i, float f) {
        boolean z = false;
        kze.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        kze.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // h59
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // h59
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(h59.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aya)) {
            return false;
        }
        aya ayaVar = (aya) obj;
        return this.b == ayaVar.b && this.c == ayaVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public aya(int i) {
        kze.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hya extends s79 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = pjf.a;
        d = "1";
        e = "2";
    }

    public hya(int i, float f) {
        boolean z = false;
        a7i.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        a7i.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // s79
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // s79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(s79.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hya)) {
            return false;
        }
        hya hyaVar = (hya) obj;
        return this.b == hyaVar.b && this.c == hyaVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public hya(int i) {
        a7i.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

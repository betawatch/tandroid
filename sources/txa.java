// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class txa extends a59 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = xec.a;
        d = "1";
        e = "2";
    }

    public txa(int i, float f) {
        boolean z = false;
        yye.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        yye.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // a59
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // a59
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(a59.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof txa)) {
            return false;
        }
        txa txaVar = (txa) obj;
        return this.b == txaVar.b && this.c == txaVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public txa(int i) {
        yye.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

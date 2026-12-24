// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ueb extends ok9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ayc.a;
        d = "1";
        e = "2";
    }

    public ueb(int i, float f) {
        boolean z = false;
        alf.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        alf.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // ok9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // ok9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ok9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ueb)) {
            return false;
        }
        ueb uebVar = (ueb) obj;
        return this.b == uebVar.b && this.c == uebVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public ueb(int i) {
        alf.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

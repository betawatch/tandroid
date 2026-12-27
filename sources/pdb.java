// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pdb extends ij9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ufe.a;
        d = "1";
        e = "2";
    }

    public pdb(int i, float f) {
        boolean z = false;
        v2h.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        v2h.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // ij9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // ij9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ij9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pdb)) {
            return false;
        }
        pdb pdbVar = (pdb) obj;
        return this.b == pdbVar.b && this.c == pdbVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public pdb(int i) {
        v2h.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}

// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lf8 extends vb9 {
    public static final String c;
    public final float b;

    static {
        String str = pmc.a;
        c = "1";
    }

    public lf8(float f) {
        m7f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // vb9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // vb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(vb9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lf8) {
            return this.b == ((lf8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public lf8() {
        this.b = -1.0f;
    }
}

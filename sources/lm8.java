// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lm8 extends ij9 {
    public static final String c;
    public final float b;

    static {
        String str = ufe.a;
        c = "1";
    }

    public lm8(float f) {
        v2h.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // ij9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // ij9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ij9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lm8) {
            return this.b == ((lm8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public lm8() {
        this.b = -1.0f;
    }
}

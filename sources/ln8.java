// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ln8 extends ik9 {
    public static final String c;
    public final float b;

    static {
        String str = ghe.a;
        c = "1";
    }

    public ln8(float f) {
        i4h.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // ik9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // ik9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ik9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ln8) {
            return this.b == ((ln8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public ln8() {
        this.b = -1.0f;
    }
}

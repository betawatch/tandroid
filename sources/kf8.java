// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kf8 extends ub9 {
    public static final String c;
    public final float b;

    static {
        String str = nmc.a;
        c = "1";
    }

    public kf8(float f) {
        k7f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // ub9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // ub9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ub9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kf8) {
            return this.b == ((kf8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public kf8() {
        this.b = -1.0f;
    }
}

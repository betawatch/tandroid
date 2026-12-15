// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nf8 extends xb9 {
    public static final String c;
    public final float b;

    static {
        String str = smc.a;
        c = "1";
    }

    public nf8(float f) {
        o7f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // xb9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // xb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(xb9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nf8) {
            return this.b == ((nf8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public nf8() {
        this.b = -1.0f;
    }
}

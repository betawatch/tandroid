// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tb8 extends b89 {
    public static final String c;
    public final float b;

    static {
        String str = gic.a;
        c = "1";
    }

    public tb8(float f) {
        v2f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // b89
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // b89
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(b89.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tb8) {
            return this.b == ((tb8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public tb8() {
        this.b = -1.0f;
    }
}

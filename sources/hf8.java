// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hf8 extends hb9 {
    public static final String c;
    public final float b;

    static {
        String str = t7f.a;
        c = "1";
    }

    public hf8(float f) {
        evh.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // hb9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // hb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(hb9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hf8) {
            return this.b == ((hf8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public hf8() {
        this.b = -1.0f;
    }
}

// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oe8 extends za9 {
    public static final String c;
    public final float b;

    static {
        String str = wkc.a;
        c = "1";
    }

    public oe8(float f) {
        p5f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // za9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // za9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(za9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe8) {
            return this.b == ((oe8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public oe8() {
        this.b = -1.0f;
    }
}

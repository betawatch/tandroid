// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dc8 extends s79 {
    public static final String c;
    public final float b;

    static {
        String str = pjf.a;
        c = "1";
    }

    public dc8(float f) {
        a7i.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // s79
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // s79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(s79.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dc8) {
            return this.b == ((dc8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public dc8() {
        this.b = -1.0f;
    }
}

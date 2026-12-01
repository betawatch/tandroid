// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class db8 extends i79 {
    public static final String c;
    public final float b;

    static {
        String str = jhc.a;
        c = "1";
    }

    public db8(float f) {
        x1f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // i79
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // i79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(i79.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof db8) {
            return this.b == ((db8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public db8() {
        this.b = -1.0f;
    }
}

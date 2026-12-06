// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jd8 extends u99 {
    public static final String c;
    public final float b;

    static {
        String str = dkc.a;
        c = "1";
    }

    public jd8(float f) {
        u4f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // u99
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // u99
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(u99.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jd8) {
            return this.b == ((jd8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public jd8() {
        this.b = -1.0f;
    }
}

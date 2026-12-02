// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class eb8 extends k79 {
    public static final String c;
    public final float b;

    static {
        String str = mhc.a;
        c = "1";
    }

    public eb8(float f) {
        y1f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // k79
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // k79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(k79.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eb8) {
            return this.b == ((eb8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public eb8() {
        this.b = -1.0f;
    }
}

// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d98 extends h59 {
    public static final String c;
    public final float b;

    static {
        String str = ifc.a;
        c = "1";
    }

    public d98(float f) {
        kze.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // h59
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // h59
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(h59.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d98) {
            return this.b == ((d98) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public d98() {
        this.b = -1.0f;
    }
}

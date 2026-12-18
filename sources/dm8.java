// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dm8 extends ti9 {
    public static final String c;
    public final float b;

    static {
        String str = ovc.a;
        c = "1";
    }

    public dm8(float f) {
        nif.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // ti9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // ti9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ti9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dm8) {
            return this.b == ((dm8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public dm8() {
        this.b = -1.0f;
    }
}

// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pn8 extends ok9 {
    public static final String c;
    public final float b;

    static {
        String str = ayc.a;
        c = "1";
    }

    public pn8(float f) {
        alf.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // ok9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // ok9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ok9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pn8) {
            return this.b == ((pn8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public pn8() {
        this.b = -1.0f;
    }
}

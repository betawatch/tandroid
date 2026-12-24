// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bh8 extends td9 {
    public static final String c;
    public final float b;

    static {
        String str = spc.a;
        c = "1";
    }

    public bh8(float f) {
        uaf.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // td9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // td9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(td9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bh8) {
            return this.b == ((bh8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public bh8() {
        this.b = -1.0f;
    }
}

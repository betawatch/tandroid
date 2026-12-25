// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pm8 extends nj9 {
    public static final String c;
    public final float b;

    static {
        String str = swc.a;
        c = "1";
    }

    public pm8(float f) {
        tjf.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // nj9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // nj9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(nj9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pm8) {
            return this.b == ((pm8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public pm8() {
        this.b = -1.0f;
    }
}

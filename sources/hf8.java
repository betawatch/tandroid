// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hf8 extends rb9 {
    public static final String c;
    public final float b;

    static {
        String str = gmc.a;
        c = "1";
    }

    public hf8(float f) {
        a7f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // rb9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // rb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(rb9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hf8) {
            return this.b == ((hf8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public hf8() {
        this.b = -1.0f;
    }
}

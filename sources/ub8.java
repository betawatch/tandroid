// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ub8 extends c89 {
    public static final String c;
    public final float b;

    static {
        String str = hic.a;
        c = "1";
    }

    public ub8(float f) {
        v2f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // c89
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // c89
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(c89.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ub8) {
            return this.b == ((ub8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public ub8() {
        this.b = -1.0f;
    }
}

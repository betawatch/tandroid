// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fe8 extends qa9 {
    public static final String c;
    public final float b;

    static {
        String str = nkc.a;
        c = "1";
    }

    public fe8(float f) {
        g5f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // qa9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // qa9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(qa9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fe8) {
            return this.b == ((fe8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public fe8() {
        this.b = -1.0f;
    }
}

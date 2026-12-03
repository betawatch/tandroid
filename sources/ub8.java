// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ub8 extends c89 {
    public static final String c;
    public final float b;

    static {
        String str = hic.a;
        c = "1";
    }

    public ub8(float f) {
        w2f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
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

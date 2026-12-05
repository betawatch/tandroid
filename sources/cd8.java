// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cd8 extends l99 {
    public static final String c;
    public final float b;

    static {
        String str = wjc.a;
        c = "1";
    }

    public cd8(float f) {
        q4f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // l99
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // l99
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(l99.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cd8) {
            return this.b == ((cd8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public cd8() {
        this.b = -1.0f;
    }
}

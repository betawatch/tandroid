// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s88 extends a59 {
    public static final String c;
    public final float b;

    static {
        String str = xec.a;
        c = "1";
    }

    public s88(float f) {
        yye.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // a59
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // a59
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(a59.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s88) {
            return this.b == ((s88) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public s88() {
        this.b = -1.0f;
    }
}

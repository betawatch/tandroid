// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class el8 extends FloatProperty {
    public el8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((wn8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((wn8) obj).b(f);
    }
}

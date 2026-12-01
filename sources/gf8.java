// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gf8 extends FloatProperty {
    public gf8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((wh8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((wh8) obj).b(f);
    }
}

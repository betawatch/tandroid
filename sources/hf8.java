// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hf8 extends FloatProperty {
    public hf8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((xh8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((xh8) obj).b(f);
    }
}

// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ej8 extends FloatProperty {
    public ej8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((tl8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((tl8) obj).b(f);
    }
}

// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ce8 extends FloatProperty {
    public ce8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((sg8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((sg8) obj).b(f);
    }
}

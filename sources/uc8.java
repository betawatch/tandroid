// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uc8 extends FloatProperty {
    public uc8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((kf8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((kf8) obj).b(f);
    }
}

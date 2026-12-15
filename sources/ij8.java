// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ij8 extends FloatProperty {
    public ij8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((am8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((am8) obj).b(f);
    }
}

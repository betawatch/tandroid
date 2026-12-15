// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lj8 extends FloatProperty {
    public lj8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((dm8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((dm8) obj).b(f);
    }
}

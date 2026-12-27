// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nq8 extends FloatProperty {
    public nq8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((et8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((et8) obj).b(f);
    }
}

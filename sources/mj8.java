// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mj8 extends FloatProperty {
    public mj8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((em8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((em8) obj).b(f);
    }
}

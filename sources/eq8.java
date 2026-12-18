// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eq8 extends FloatProperty {
    public eq8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((vs8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((vs8) obj).b(f);
    }
}

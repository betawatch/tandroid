// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sr8 extends FloatProperty {
    public sr8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((iu8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((iu8) obj).b(f);
    }
}

// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

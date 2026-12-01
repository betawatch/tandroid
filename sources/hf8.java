// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

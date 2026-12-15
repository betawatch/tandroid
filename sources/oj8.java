// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oj8 extends FloatProperty {
    public oj8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((gm8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((gm8) obj).b(f);
    }
}

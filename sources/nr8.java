// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nr8 extends FloatProperty {
    public nr8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((eu8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((eu8) obj).b(f);
    }
}

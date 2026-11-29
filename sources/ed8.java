// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ed8 extends FloatProperty {
    public ed8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((uf8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((uf8) obj).b(f);
    }
}

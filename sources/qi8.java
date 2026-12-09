// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qi8 extends FloatProperty {
    public qi8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((jl8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((jl8) obj).b(f);
    }
}

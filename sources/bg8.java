// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bg8 extends FloatProperty {
    public bg8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((qi8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((qi8) obj).b(f);
    }
}

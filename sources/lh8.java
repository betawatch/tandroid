// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lh8 extends FloatProperty {
    public lh8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((ck8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((ck8) obj).b(f);
    }
}

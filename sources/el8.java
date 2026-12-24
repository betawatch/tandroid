// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class el8 extends FloatProperty {
    public el8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((wn8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((wn8) obj).b(f);
    }
}

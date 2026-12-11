// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hi8 extends FloatProperty {
    public hi8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((al8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((al8) obj).b(f);
    }
}

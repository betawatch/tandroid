// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sq8 extends FloatProperty {
    public sq8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((it8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((it8) obj).b(f);
    }
}

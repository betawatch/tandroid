// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eh8 extends FloatProperty {
    public eh8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((uj8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((uj8) obj).b(f);
    }
}

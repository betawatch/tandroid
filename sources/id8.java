// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class id8 extends FloatProperty {
    public id8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((wf8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((wf8) obj).b(f);
    }
}

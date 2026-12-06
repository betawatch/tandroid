// default package

import android.text.Editable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile tz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new xva(cls, charSequence) : super.newEditable(charSequence);
    }
}

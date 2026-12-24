// default package

import android.text.Editable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o44 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile o44 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new u7b(cls, charSequence) : super.newEditable(charSequence);
    }
}

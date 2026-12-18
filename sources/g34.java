// default package

import android.text.Editable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g34 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile g34 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new y5b(cls, charSequence) : super.newEditable(charSequence);
    }
}

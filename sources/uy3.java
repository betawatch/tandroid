// default package

import android.text.Editable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uy3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile uy3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new ita(cls, charSequence) : super.newEditable(charSequence);
    }
}

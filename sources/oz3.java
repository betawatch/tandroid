// default package

import android.text.Editable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile oz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new bua(cls, charSequence) : super.newEditable(charSequence);
    }
}

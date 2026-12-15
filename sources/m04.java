// default package

import android.text.Editable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile m04 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new aya(cls, charSequence) : super.newEditable(charSequence);
    }
}
